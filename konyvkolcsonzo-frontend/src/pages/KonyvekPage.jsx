import { useEffect, useState } from 'react';
import api from '../api/api';
import { useAuth } from '../context/AuthContext';

export default function KonyvekPage() {
    const [konyvek, setKonyvek] = useState([]);
    const [kolcsonzesek, setKolcsonzesek] = useState([]);
    const [kategoriak, setKategoriak] = useState([]);
    const [currentUserId, setCurrentUserId] = useState(null);
    const [megnevezes, setMegnevezes] = useState('');
    const [azonositoKod, setAzonositoKod] = useState('');
    const [kategoriaId, setKategoriaId] = useState('1');
    const { user } = useAuth();

    const loadData = async () => {
        try {
            const [konyvRes, katRes, felhRes, kolcsRes] = await Promise.all([
                api.get('/konyvek'),
                api.get('/kategoriak').catch(() => ({ data: [] })),
                api.get('/felhasznalok').catch(() => ({ data: [] })),
                api.get('/kolcsonzesek').catch(() => ({ data: [] }))
            ]);

            setKonyvek(konyvRes.data);
            setKategoriak(katRes.data);
            setKolcsonzesek(kolcsRes.data);

            if (katRes.data.length > 0) {
                setKategoriaId(katRes.data[0].id);
            }

            if (user?.username && felhRes.data.length > 0) {
                const me = felhRes.data.find((f) => f.felhasznalonev === user.username);
                if (me) {
                    setCurrentUserId(me.id);
                }
            }
        } catch (err) {
            console.error('Hiba a betöltéskor', err);
        }
    };

    useEffect(() => {
        loadData();
    }, [user]);

    const handleAdd = async (e) => {
        e.preventDefault();
        try {
            await api.post('/konyvek', {
                megnevezes,
                azonositoKod,
                statusz: 'ELERHETO',
                kategoriaId: Number(kategoriaId)
            });
            setMegnevezes('');
            setAzonositoKod('');
            loadData();
        } catch (err) {
            alert('Hiba a könyv felvitelekor!');
        }
    };

    const handleDelete = async (id) => {
        if (!window.confirm('Biztosan törlöd ezt a könyvet?')) return;
        try {
            await api.delete(`/konyvek/${id}`);
            loadData();
        } catch (err) {
            alert('Nem törölhető (lehet, hogy tartozik hozzá kölcsönzés).');
        }
    };

    const handleKolcsonoz = async (konyvId) => {
        if (!currentUserId) {
            alert('Nem sikerült azonosítani a bejelentkezett felhasználót!');
            return;
        }
        try {
            const res = await api.post('/kolcsonzesek', {
                konyvId: Number(konyvId),
                felhasznaloId: Number(currentUserId)
            });
            alert(`Sikeres kölcsönzés!\nVisszahozási határidő (1 hónap): ${res.data.tervezettVisszahozatal}`);
            loadData();
        } catch (err) {
            alert('Hiba a kölcsönzéskor!');
        }
    };

    const handleVisszahoz = async (kolcsonzes) => {
        try {
            await api.put(`/kolcsonzesek/${kolcsonzes.id}/visszahoz`);
            const ma = new Date().toISOString().split('T')[0];
            if (kolcsonzes.tervezettVisszahozatal && ma > kolcsonzes.tervezettVisszahozatal) {
                alert('A könyvet visszavettük, DE túllépted a határidőt! 10 000 Ft késedelmi díj került felszámításra.');
            } else {
                alert('Köszönjük, a könyvet határidőn belül visszahoztad!');
            }
            loadData();
        } catch (err) {
            alert('Hiba a könyv visszavételekor!');
        }
    };

    const getAktivKolcsonzes = (konyvId) => {
        return kolcsonzesek.find((k) => k.konyvId === konyvId && k.statusz === 'AKTIV');
    };

    return (
        <div>
            <h2>Könyvkatalógus</h2>

            {user?.isAdmin && (
                <form onSubmit={handleAdd} className="inline-form">
                    <input
                        type="text"
                        placeholder="Könyv címe"
                        value={megnevezes}
                        onChange={(e) => setMegnevezes(e.target.value)}
                        required
                    />
                    <input
                        type="text"
                        placeholder="Azonosító kód (pl. KONYV-004)"
                        value={azonositoKod}
                        onChange={(e) => setAzonositoKod(e.target.value)}
                        required
                    />
                    <select value={kategoriaId} onChange={(e) => setKategoriaId(e.target.value)}>
                        {kategoriak.map((k) => (
                            <option key={k.id} value={k.id}>{k.nev}</option>
                        ))}
                    </select>
                    <button type="submit">+ Új könyv</button>
                </form>
            )}

            <table>
                <thead>
                <tr>
                    <th>ID</th>
                    <th>Cím</th>
                    <th>Azonosító</th>
                    <th>Státusz / Határidő</th>
                    <th>Műveletek</th>
                </tr>
                </thead>
                <tbody>
                {konyvek.map((k) => {
                    const aktivKolcs = getAktivKolcsonzes(k.id);
                    const isSajatKolcsonzes = aktivKolcs && aktivKolcs.felhasznaloId === currentUserId;
                    const isLejart = aktivKolcs && aktivKolcs.tervezettVisszahozatal < new Date().toISOString().split('T')[0];

                    // Státusz jelvény stílusa és szövege
                    let badgeStyle = {};
                    let badgeClass = 'badge-ok';
                    let badgeText = k.statusz;

                    if (k.statusz !== 'ELERHETO') {
                        if (isSajatKolcsonzes) {
                            badgeClass = '';
                            badgeStyle = {
                                background: '#dbeafe',
                                color: '#1e40af',
                                padding: '4px 8px',
                                borderRadius: '4px',
                                fontSize: '12px',
                                fontWeight: 'bold'
                            };
                            badgeText = 'NÁLAD VAN (SAJÁT)';
                        } else {
                            badgeClass = 'badge-warn';
                            badgeText = 'KIKÖLCSÖNÖZVE (MÁSNÁL)';
                        }
                    }

                    return (
                        <tr key={k.id}>
                            <td>{k.id}</td>
                            <td>{k.megnevezes}</td>
                            <td>{k.azonositoKod}</td>
                            <td>
                  <span className={badgeClass} style={badgeStyle}>
                    {badgeText}
                  </span>
                                {aktivKolcs && (
                                    <div style={{ fontSize: '12px', marginTop: '4px', color: isLejart ? '#dc2626' : '#475569' }}>
                                        Határidő: <b>{aktivKolcs.tervezettVisszahozatal}</b>
                                        {isLejart && ' (LEJÁRT!)'}
                                    </div>
                                )}
                            </td>
                            <td>
                                {k.statusz === 'ELERHETO' && (
                                    <button onClick={() => handleKolcsonoz(k.id)}>Kölcsönzés</button>
                                )}

                                {aktivKolcs && (isSajatKolcsonzes || user?.isAdmin) && (
                                    <button
                                        style={{ backgroundColor: '#059669' }}
                                        onClick={() => handleVisszahoz(aktivKolcs)}
                                    >
                                        Visszahoz
                                    </button>
                                )}

                                {user?.isAdmin && (
                                    <button className="btn-danger" onClick={() => handleDelete(k.id)}>Törlés</button>
                                )}
                            </td>
                        </tr>
                    );
                })}
                </tbody>
            </table>
        </div>
    );
}
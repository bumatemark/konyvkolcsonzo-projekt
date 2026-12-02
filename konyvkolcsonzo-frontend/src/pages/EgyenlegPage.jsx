import { useEffect, useState } from 'react';
import api from '../api/api';
import { useAuth } from '../context/AuthContext';

export default function EgyenlegPage() {
    const [sajatDijak, setSajatDijak] = useState([]);
    const [osszesTartozas, setOsszesTartozas] = useState(0);
    const { user } = useAuth();

    const loadEgyenleg = async () => {
        try {
            const [dijRes, kolcsRes, felhRes] = await Promise.all([
                api.get('/kesedelmi-dijak'),
                api.get('/kolcsonzesek'),
                api.get('/felhasznalok')
            ]);

            const me = felhRes.data.find((f) => f.felhasznalonev === user?.username);
            const sajatKolcsonzesIds = me
                ? kolcsRes.data.filter((k) => k.felhasznaloId === me.id).map((k) => k.id)
                : [];

            // Ha a DTO tartalmazza a kolcsonzesId-t, leszűrjük a sajátokra; ha nem, az összeset mutatjuk
            const szurtDijak = dijRes.data.filter((d) =>
                d.kolcsonzesId ? sajatKolcsonzesIds.includes(d.kolcsonzesId) : true
            );

            setSajatDijak(szurtDijak);

            const vegosszeg = szurtDijak
                .filter((d) => !d.kifizetve)
                .reduce((sum, d) => sum + Number(d.osszeg || 0), 0);

            setOsszesTartozas(vegosszeg);
        } catch (err) {
            console.error('Hiba az egyenleg betöltésekor', err);
        }
    };

    useEffect(() => {
        if (user) {
            loadEgyenleg();
        }
    }, [user]);

    return (
        <div>
            <h2>💰 Saját egyenleg és késedelmi díjak</h2>

            <div
                style={{
                    background: osszesTartozas > 0 ? '#fef2f2' : '#f0fdf4',
                    border: `1px solid ${osszesTartozas > 0 ? '#fca5a5' : '#86efac'}`,
                    padding: '20px',
                    borderRadius: '8px',
                    marginBottom: '25px'
                }}
            >
                <div style={{ fontSize: '14px', color: '#475569' }}>Felhasználó: <b>{user?.username}</b></div>
                <div style={{ fontSize: '24px', fontWeight: 'bold', marginTop: '8px', color: osszesTartozas > 0 ? '#dc2626' : '#166534' }}>
                    Jelenlegi tartozás: {osszesTartozas.toLocaleString('hu-HU')} Ft
                </div>
                <div style={{ fontSize: '13px', marginTop: '6px', color: '#64748b' }}>
                    Minden határidőn túl visszahozott könyv után egységesen 10 000 Ft késedelmi díj kerül felszámításra.
                </div>
            </div>

            <h3>Részletezés</h3>
            {sajatDijak.length === 0 ? (
                <p>Nincs rögzített késedelmi díjad. Minden könyvet időben visszahoztál!</p>
            ) : (
                <table>
                    <thead>
                    <tr>
                        <th>Díj ID</th>
                        <th>Összeg</th>
                        <th>Státusz</th>
                    </tr>
                    </thead>
                    <tbody>
                    {sajatDijak.map((d) => (
                        <tr key={d.id}>
                            <td>#{d.id}</td>
                            <td><b>{Number(d.osszeg).toLocaleString('hu-HU')} Ft</b></td>
                            <td>
                  <span className={d.kifizetve ? 'badge-ok' : 'badge-warn'}>
                    {d.kifizetve ? 'Kifizetve' : 'Tartozás (Nincs befizetve)'}
                  </span>
                            </td>
                        </tr>
                    ))}
                    </tbody>
                </table>
            )}
        </div>
    );
}
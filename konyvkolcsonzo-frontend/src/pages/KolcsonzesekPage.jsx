import { useEffect, useState } from 'react';
import api from '../api/api';
import { useAuth } from '../context/AuthContext';

export default function KolcsonzesekPage() {
    const [kolcsonzesek, setKolcsonzesek] = useState([]);
    const [dijak, setDijak] = useState([]);
    const { user } = useAuth();

    const loadData = async () => {
        try {
            const [kolcsRes, dijRes] = await Promise.all([
                api.get('/kolcsonzesek'),
                api.get('/kesedelmi-dijak').catch(() => ({ data: [] }))
            ]);
            setKolcsonzesek(kolcsRes.data);
            setDijak(dijRes.data);
        } catch (err) {
            console.error(err);
        }
    };

    useEffect(() => {
        loadData();
    }, []);

    const handleVisszahoz = async (id) => {
        try {
            await api.put(`/kolcsonzesek/${id}/visszahoz`);
            alert('Könyv visszavéve!');
            loadData();
        } catch (err) {
            alert('Hiba a visszavétel során!');
        }
    };

    return (
        <div>
            <h2>Kölcsönzések</h2>
            <table>
                <thead>
                <tr>
                    <th>ID</th>
                    <th>Könyv</th>
                    <th>Felhasználó</th>
                    <th>Kölcsönzés dátuma</th>
                    <th>Határidő</th>
                    <th>Visszahozva</th>
                    <th>Státusz</th>
                    <th>Művelet</th>
                </tr>
                </thead>
                <tbody>
                {kolcsonzesek.map((k) => (
                    <tr key={k.id}>
                        <td>{k.id}</td>
                        <td>{k.konyvMegnevezes || k.konyvId}</td>
                        <td>{k.felhasznalonev || k.felhasznaloId}</td>
                        <td>{k.kolcsonzesDatuma}</td>
                        <td>{k.tervezettVisszahozatal}</td>
                        <td>{k.tenylegesVisszahozatal || '-'}</td>
                        <td>{k.statusz}</td>
                        <td>
                            {user?.isAdmin && k.statusz === 'AKTIV' && (
                                <button onClick={() => handleVisszahoz(k.id)}>Visszahoz</button>
                            )}
                        </td>
                    </tr>
                ))}
                </tbody>
            </table>

            {dijak.length > 0 && (
                <>
                    <h3 style={{ marginTop: '30px' }}>Késedelmi díjak</h3>
                    <table>
                        <thead>
                        <tr>
                            <th>ID</th>
                            <th>Összeg</th>
                            <th>Kifizetve</th>
                        </tr>
                        </thead>
                        <tbody>
                        {dijak.map((d) => (
                            <tr key={d.id}>
                                <td>{d.id}</td>
                                <td>{d.osszeg} Ft</td>
                                <td>{d.kifizetve ? 'Igen' : 'Nem'}</td>
                            </tr>
                        ))}
                        </tbody>
                    </table>
                </>
            )}
        </div>
    );
}
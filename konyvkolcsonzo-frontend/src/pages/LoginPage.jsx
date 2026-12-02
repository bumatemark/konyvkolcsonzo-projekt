import { useState } from 'react';
import { useNavigate, Link } from 'react-router-dom';
import api from '../api/api';
import { useAuth } from '../context/AuthContext';

export default function LoginPage() {
    const [felhasznalonev, setFelhasznalonev] = useState('');
    const [jelszo, setJelszo] = useState('');
    const [error, setError] = useState('');
    const { login } = useAuth();
    const navigate = useNavigate();

    const handleSubmit = async (e) => {
        e.preventDefault();
        setError('');
        try {
            const res = await api.post('/auth/login', { felhasznalonev, jelszo });
            login(res.data);
            navigate('/konyvek');
        } catch (err) {
            setError('Hibás felhasználónév vagy jelszó!');
        }
    };

    return (
        <div className="auth-box">
            <h2>Bejelentkezés</h2>
            {error && <p className="error">{error}</p>}
            <form onSubmit={handleSubmit}>
                <input
                    type="text"
                    placeholder="Felhasználónév (pl. admin)"
                    value={felhasznalonev}
                    onChange={(e) => setFelhasznalonev(e.target.value)}
                    required
                />
                <input
                    type="password"
                    placeholder="Jelszó (pl. jelszo123)"
                    value={jelszo}
                    onChange={(e) => setJelszo(e.target.value)}
                    required
                />
                <button type="submit">Belépés</button>
            </form>
            <p>Még nincs fiókod? <Link to="/register">Regisztráció</Link></p>
        </div>
    );
}
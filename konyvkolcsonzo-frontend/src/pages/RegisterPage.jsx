import { useState } from 'react';
import { useNavigate, Link } from 'react-router-dom';
import api from '../api/api';

export default function RegisterPage() {
    const [felhasznalonev, setFelhasznalonev] = useState('');
    const [email, setEmail] = useState('');
    const [jelszo, setJelszo] = useState('');
    const [error, setError] = useState('');
    const navigate = useNavigate();

    const handleSubmit = async (e) => {
        e.preventDefault();
        setError('');
        try {
            await api.post('/auth/register', { felhasznalonev, email, jelszo });
            alert('Sikeres regisztráció! Most már bejelentkezhetsz.');
            navigate('/login');
        } catch (err) {
            setError('Hiba a regisztráció során (lehet, hogy foglalt a név vagy email).');
        }
    };

    return (
        <div className="auth-box">
            <h2>Regisztráció</h2>
            {error && <p className="error">{error}</p>}
            <form onSubmit={handleSubmit}>
                <input
                    type="text"
                    placeholder="Felhasználónév"
                    value={felhasznalonev}
                    onChange={(e) => setFelhasznalonev(e.target.value)}
                    required
                />
                <input
                    type="email"
                    placeholder="E-mail cím"
                    value={email}
                    onChange={(e) => setEmail(e.target.value)}
                    required
                />
                <input
                    type="password"
                    placeholder="Jelszó"
                    value={jelszo}
                    onChange={(e) => setJelszo(e.target.value)}
                    required
                />
                <button type="submit">Regisztráció</button>
            </form>
            <p>Van már fiókod? <Link to="/login">Bejelentkezés</Link></p>
        </div>
    );
}
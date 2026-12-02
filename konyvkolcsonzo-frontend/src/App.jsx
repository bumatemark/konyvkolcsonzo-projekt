import { BrowserRouter, Routes, Route, Link, Navigate } from 'react-router-dom';
import { AuthProvider, useAuth } from './context/AuthContext';
import LoginPage from './pages/LoginPage';
import RegisterPage from './pages/RegisterPage';
import KonyvekPage from './pages/KonyvekPage';
import KolcsonzesekPage from './pages/KolcsonzesekPage';
import EgyenlegPage from './pages/EgyenlegPage';

function Navbar() {
    const { user, logout, isAuthenticated } = useAuth();
    if (!isAuthenticated) return null;

    return (
        <nav className="navbar">
            <div className="nav-links">
                <strong>📚 Könyvkölcsönző</strong>
                <Link to="/konyvek">Könyvek</Link>
                <Link to="/kolcsonzesek">Kölcsönzések</Link>
            </div>
            <div style={{ display: 'flex', alignItems: 'center', gap: '12px' }}>
                <Link to="/egyenleg">
                    <button style={{ backgroundColor: '#f59e0b', color: '#1e293b', fontWeight: 'bold' }}>
                        💰 Egyenleg
                    </button>
                </Link>
                <span>
          Belépve: <b>{user?.username}</b> ({user?.isAdmin ? 'Admin' : 'Olvasó'})
        </span>
                <button onClick={logout} className="btn-danger">Kijelentkezés</button>
            </div>
        </nav>
    );
}

function ProtectedRoute({ children }) {
    const { isAuthenticated } = useAuth();
    return isAuthenticated ? children : <Navigate to="/login" />;
}

export default function App() {
    return (
        <AuthProvider>
            <BrowserRouter>
                <Navbar />
                <div className="container">
                    <Routes>
                        <Route path="/login" element={<LoginPage />} />
                        <Route path="/register" element={<RegisterPage />} />
                        <Route path="/konyvek" element={<ProtectedRoute><KonyvekPage /></ProtectedRoute>} />
                        <Route path="/kolcsonzesek" element={<ProtectedRoute><KolcsonzesekPage /></ProtectedRoute>} />
                        <Route path="/egyenleg" element={<ProtectedRoute><EgyenlegPage /></ProtectedRoute>} />
                        <Route path="*" element={<Navigate to="/konyvek" />} />
                    </Routes>
                </div>
            </BrowserRouter>
        </AuthProvider>
    );
}
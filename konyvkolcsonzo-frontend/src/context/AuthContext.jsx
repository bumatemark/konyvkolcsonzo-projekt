import { createContext, useState, useEffect, useContext } from 'react';

const AuthContext = createContext(null);

// Segédfüggvény a JWT token payload részének dekódolásához
function parseJwt(token) {
    try {
        const base64Url = token.split('.')[1];
        const base64 = base64Url.replace(/-/g, '+').replace(/_/g, '/');
        const jsonPayload = decodeURIComponent(
            window
                .atob(base64)
                .split('')
                .map((c) => '%' + ('00' + c.charCodeAt(0).toString(16)).slice(-2))
                .join('')
        );
        return JSON.parse(jsonPayload);
    } catch (e) {
        return null;
    }
}

export function AuthProvider({ children }) {
    const [token, setToken] = useState(() => localStorage.getItem('token'));
    const [user, setUser] = useState(null);

    useEffect(() => {
        if (token) {
            const decoded = parseJwt(token);
            if (decoded && decoded.exp * 1000 > Date.now()) {
                // Különböző JWT struktúrák kezelése a szerepkörök kiolvasásához
                const rawRoles = decoded.roles || decoded.authorities || [];
                const roles = Array.isArray(rawRoles)
                    ? rawRoles.map((r) => (typeof r === 'string' ? r : r.authority))
                    : [];

                setUser({
                    username: decoded.sub,
                    roles: roles,
                    isAdmin: roles.includes('ROLE_ADMIN'),
                });
            } else {
                logout();
            }
        } else {
            setUser(null);
        }
    }, [token]);

    const login = (newToken) => {
        localStorage.setItem('token', newToken);
        setToken(newToken);
    };

    const logout = () => {
        localStorage.removeItem('token');
        setToken(null);
        setUser(null);
    };

    return (
        <AuthContext.Provider value={{ token, user, login, logout, isAuthenticated: !!token }}>
            {children}
        </AuthContext.Provider>
    );
}

export const useAuth = () => useContext(AuthContext);
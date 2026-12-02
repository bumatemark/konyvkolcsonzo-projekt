package hu.unideb.inf.konyvkolcsonzo.security;

import hu.unideb.inf.konyvkolcsonzo.data.repository.FelhasznaloRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

    private final FelhasznaloRepository felhasznaloRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return felhasznaloRepository.findByFelhasznalonev(username)
                .orElseThrow(() -> new UsernameNotFoundException("Felhasználó nem található: " + username));
    }
}
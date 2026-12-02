package hu.unideb.inf.konyvkolcsonzo.security;

import hu.unideb.inf.konyvkolcsonzo.data.entity.FelhasznaloEntity;
import hu.unideb.inf.konyvkolcsonzo.data.repository.FelhasznaloRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final FelhasznaloRepository felhasznaloRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        felhasznaloRepository.findByFelhasznalonev("admin").ifPresent(admin -> {
            admin.setJelszo(passwordEncoder.encode("jelszo123"));
            felhasznaloRepository.save(admin);
        });

        felhasznaloRepository.findByFelhasznalonev("teszt_elek").ifPresent(user -> {
            user.setJelszo(passwordEncoder.encode("jelszo123"));
            felhasznaloRepository.save(user);
        });
    }
}
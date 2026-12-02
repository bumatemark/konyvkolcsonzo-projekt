package hu.unideb.inf.konyvkolcsonzo.data.repository;

import hu.unideb.inf.konyvkolcsonzo.data.entity.FelhasznaloEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface FelhasznaloRepository extends JpaRepository<FelhasznaloEntity, Long> {
    Optional<FelhasznaloEntity> findByFelhasznalonev(String felhasznalonev);
    Optional<FelhasznaloEntity> findByEmail(String email);
}
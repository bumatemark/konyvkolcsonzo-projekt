package hu.unideb.inf.konyvkolcsonzo.data.repository;

import hu.unideb.inf.konyvkolcsonzo.data.entity.KonyvEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface KonyvRepository extends JpaRepository<KonyvEntity, Long> {
    Optional<KonyvEntity> findByAzonositoKod(String azonositoKod);
}
package hu.unideb.inf.konyvkolcsonzo.data.repository;

import hu.unideb.inf.konyvkolcsonzo.data.entity.KategoriaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface KategoriaRepository extends JpaRepository<KategoriaEntity, Long> {
}
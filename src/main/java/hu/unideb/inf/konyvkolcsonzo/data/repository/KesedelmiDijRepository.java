package hu.unideb.inf.konyvkolcsonzo.data.repository;

import hu.unideb.inf.konyvkolcsonzo.data.entity.KesedelmiDijEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface KesedelmiDijRepository extends JpaRepository<KesedelmiDijEntity, Long> {
}
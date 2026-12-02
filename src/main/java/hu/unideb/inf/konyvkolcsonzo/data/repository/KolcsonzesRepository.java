package hu.unideb.inf.konyvkolcsonzo.data.repository;

import hu.unideb.inf.konyvkolcsonzo.data.entity.KolcsonzesEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface KolcsonzesRepository extends JpaRepository<KolcsonzesEntity, Long> {
    List<KolcsonzesEntity> findAllByFelhasznaloId(Long felhasznaloId);
    List<KolcsonzesEntity> findAllByStatusz(String statusz);
}
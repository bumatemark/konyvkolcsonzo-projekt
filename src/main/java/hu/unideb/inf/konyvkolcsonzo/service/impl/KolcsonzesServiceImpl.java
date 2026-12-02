package hu.unideb.inf.konyvkolcsonzo.service.impl;

import hu.unideb.inf.konyvkolcsonzo.data.entity.FelhasznaloEntity;
import hu.unideb.inf.konyvkolcsonzo.data.entity.KesedelmiDijEntity;
import hu.unideb.inf.konyvkolcsonzo.data.entity.KolcsonzesEntity;
import hu.unideb.inf.konyvkolcsonzo.data.entity.KonyvEntity;
import hu.unideb.inf.konyvkolcsonzo.data.repository.FelhasznaloRepository;
import hu.unideb.inf.konyvkolcsonzo.data.repository.KesedelmiDijRepository;
import hu.unideb.inf.konyvkolcsonzo.data.repository.KolcsonzesRepository;
import hu.unideb.inf.konyvkolcsonzo.data.repository.KonyvRepository;
import hu.unideb.inf.konyvkolcsonzo.service.KolcsonzesService;
import hu.unideb.inf.konyvkolcsonzo.service.dto.KolcsonzesDisplayDto;
import hu.unideb.inf.konyvkolcsonzo.service.dto.KolcsonzesSaveDto;
import hu.unideb.inf.konyvkolcsonzo.service.mapper.KolcsonzesMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class KolcsonzesServiceImpl implements KolcsonzesService {

    private final KolcsonzesRepository kolcsonzesRepository;
    private final FelhasznaloRepository felhasznaloRepository;
    private final KonyvRepository konyvRepository;
    private final KesedelmiDijRepository kesedelmiDijRepository;
    private final KolcsonzesMapper kolcsonzesMapper;

    @Override
    @Transactional
    public KolcsonzesDisplayDto save(KolcsonzesSaveDto dto) {
        FelhasznaloEntity felhasznalo = felhasznaloRepository.findById(dto.getFelhasznaloId())
                .orElseThrow(() -> new RuntimeException("A felhasználó nem található ezzel az ID-val: " + dto.getFelhasznaloId()));

        KonyvEntity konyv = konyvRepository.findById(dto.getKonyvId())
                .orElseThrow(() -> new RuntimeException("A könyv nem található ezzel az ID-val: " + dto.getKonyvId()));

        if (!"ELERHETO".equalsIgnoreCase(konyv.getStatusz())) {
            throw new RuntimeException("A könyv jelenleg nem kölcsönözhető! Státusz: " + konyv.getStatusz());
        }

        konyv.setStatusz("KIKOLCSONOZVE");
        konyvRepository.save(konyv);

        KolcsonzesEntity entity = kolcsonzesMapper.toEntity(dto);
        entity.setFelhasznalo(felhasznalo);
        entity.setKonyv(konyv);
        entity.setKolcsonzesDatuma(LocalDate.now());
        if (entity.getTervezettVisszahozatal() == null) {
            entity.setTervezettVisszahozatal(LocalDate.now().plusMonths(1));
        }
        entity.setStatusz("AKTIV");

        KolcsonzesEntity saved = kolcsonzesRepository.save(entity);
        return kolcsonzesMapper.toDisplayDto(saved);
    }

    @Override
    public List<KolcsonzesDisplayDto> findAll() {
        return kolcsonzesMapper.toDisplayDtos(kolcsonzesRepository.findAll());
    }

    @Override
    public KolcsonzesDisplayDto findById(Long id) {
        KolcsonzesEntity entity = kolcsonzesRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("A kölcsönzés nem található ezzel az ID-val: " + id));
        return kolcsonzesMapper.toDisplayDto(entity);
    }

    @Override
    @Transactional
    public KolcsonzesDisplayDto visszahoz(Long id) {
        KolcsonzesEntity kolcsonzes = kolcsonzesRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("A kölcsönzés nem található ezzel az ID-val: " + id));

        if ("LEZART".equalsIgnoreCase(kolcsonzes.getStatusz())) {
            throw new RuntimeException("Ez a kölcsönzés már korábban le lett zárva!");
        }

        LocalDate ma = LocalDate.now();
        kolcsonzes.setTenylegesVisszahozatal(ma);
        kolcsonzes.setStatusz("LEZART");

        KonyvEntity konyv = kolcsonzes.getKonyv();
        konyv.setStatusz("ELERHETO");
        konyvRepository.save(konyv);

        // Fix 10 000 Ft késedelmi díj felszámítása minden késve visszahozott könyvre
        if (kolcsonzes.getTervezettVisszahozatal() != null && ma.isAfter(kolcsonzes.getTervezettVisszahozatal())) {
            KesedelmiDijEntity dij = new KesedelmiDijEntity();
            dij.setKolcsonzes(kolcsonzes);
            dij.setOsszeg(BigDecimal.valueOf(10000));
            dij.setKifizetve(false);
            kesedelmiDijRepository.save(dij);
        }

        KolcsonzesEntity updated = kolcsonzesRepository.save(kolcsonzes);
        return kolcsonzesMapper.toDisplayDto(updated);
    }

    @Override
    public void deleteById(Long id) {
        if (!kolcsonzesRepository.existsById(id)) {
            throw new RuntimeException("Nem törölhető, mert a kölcsönzés nem található ezzel az ID-val: " + id);
        }
        kolcsonzesRepository.deleteById(id);
    }
}
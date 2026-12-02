package hu.unideb.inf.konyvkolcsonzo.service.impl;

import hu.unideb.inf.konyvkolcsonzo.data.entity.KategoriaEntity;
import hu.unideb.inf.konyvkolcsonzo.data.entity.KonyvEntity;
import hu.unideb.inf.konyvkolcsonzo.data.repository.KategoriaRepository;
import hu.unideb.inf.konyvkolcsonzo.data.repository.KonyvRepository;
import hu.unideb.inf.konyvkolcsonzo.service.KonyvService;
import hu.unideb.inf.konyvkolcsonzo.service.dto.KonyvDisplayDto;
import hu.unideb.inf.konyvkolcsonzo.service.dto.KonyvSaveDto;
import hu.unideb.inf.konyvkolcsonzo.service.mapper.KonyvMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class KonyvServiceImpl implements KonyvService {

    private final KonyvRepository konyvRepository;
    private final KategoriaRepository kategoriaRepository;
    private final KonyvMapper konyvMapper;

    @Override
    public KonyvDisplayDto save(KonyvSaveDto dto) {
        // 1. Ellenőrizzük, hogy létezik-e a megadott kategória
        KategoriaEntity kategoria = kategoriaRepository.findById(dto.getKategoriaId())
                .orElseThrow(() -> new RuntimeException("A megadott kategória nem található ezzel az ID-val: " + dto.getKategoriaId()));

        // 2. DTO -> Entity átalakítás
        KonyvEntity entity = konyvMapper.toEntity(dto);

        // 3. Hozzárendeljük a tényleges, adatbázisból lekért kategóriát (így a kategória neve is meglesz a visszatérő DTO-ban)
        entity.setKategoria(kategoria);

        // Ha a státusz nem lett megadva, alapértelmezetten legyen "ELERHETO"
        if (entity.getStatusz() == null || entity.getStatusz().isBlank()) {
            entity.setStatusz("ELERHETO");
        }

        // 4. Mentés és visszaalakítás DisplayDto-vá
        KonyvEntity savedEntity = konyvRepository.save(entity);
        return konyvMapper.toDisplayDto(savedEntity);
    }

    @Override
    public List<KonyvDisplayDto> findAll() {
        List<KonyvEntity> entities = konyvRepository.findAll();
        return konyvMapper.toDisplayDtos(entities);
    }

    @Override
    public KonyvDisplayDto findById(Long id) {
        KonyvEntity entity = konyvRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("A könyv nem található ezzel az ID-val: " + id));
        return konyvMapper.toDisplayDto(entity);
    }

    @Override
    public KonyvDisplayDto update(Long id, KonyvSaveDto dto) {
        // 1. Megkeressük a módosítandó könyvet
        KonyvEntity existingKonyv = konyvRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("A könyv nem található ezzel az ID-val: " + id));

        // 2. Megkeressük az új kategóriát
        KategoriaEntity kategoria = kategoriaRepository.findById(dto.getKategoriaId())
                .orElseThrow(() -> new RuntimeException("A megadott kategória nem található ezzel az ID-val: " + dto.getKategoriaId()));

        // 3. Frissítjük az adatokat
        existingKonyv.setMegnevezes(dto.getMegnevezes()); // Ha cim-re nevezted át az Entity-ben, akkor setCim!
        existingKonyv.setAzonositoKod(dto.getAzonositoKod());
        existingKonyv.setStatusz(dto.getStatusz());
        existingKonyv.setKategoria(kategoria);

        // 4. Mentés és visszatérés
        KonyvEntity updatedKonyv = konyvRepository.save(existingKonyv);
        return konyvMapper.toDisplayDto(updatedKonyv);
    }

    @Override
    public void deleteById(Long id) {
        if (!konyvRepository.existsById(id)) {
            throw new RuntimeException("Nem törölhető, mert a könyv nem található ezzel az ID-val: " + id);
        }
        konyvRepository.deleteById(id);
    }
}
package hu.unideb.inf.konyvkolcsonzo.service.impl;

import hu.unideb.inf.konyvkolcsonzo.data.entity.KategoriaEntity;
import hu.unideb.inf.konyvkolcsonzo.data.repository.KategoriaRepository;
import hu.unideb.inf.konyvkolcsonzo.service.KategoriaService;
import hu.unideb.inf.konyvkolcsonzo.service.dto.KategoriaDto;
import hu.unideb.inf.konyvkolcsonzo.service.mapper.KategoriaMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class KategoriaServiceImpl implements KategoriaService {

    private final KategoriaRepository kategoriaRepository;
    private final KategoriaMapper kategoriaMapper;

    @Override
    public KategoriaDto save(KategoriaDto dto) {
        // 1. DTO -> Entity átalakítás
        KategoriaEntity entity = kategoriaMapper.toEntity(dto);
        // 2. Mentés az adatbázisba
        KategoriaEntity savedEntity = kategoriaRepository.save(entity);
        // 3. Mentett Entity -> DTO visszaalakítás és visszatérés
        return kategoriaMapper.toDto(savedEntity);
    }

    @Override
    public List<KategoriaDto> findAll() {
        List<KategoriaEntity> entities = kategoriaRepository.findAll();
        return kategoriaMapper.toDtos(entities);
    }

    @Override
    public KategoriaDto findById(Long id) {
        KategoriaEntity entity = kategoriaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("A kategória nem található ezzel az ID-val: " + id));
        return kategoriaMapper.toDto(entity);
    }

    @Override
    public KategoriaDto update(Long id, KategoriaDto dto) {
        // Ellenőrizzük, hogy létezik-e a módosítani kívánt kategória
        KategoriaEntity existingEntity = kategoriaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("A kategória nem található ezzel az ID-val: " + id));

        // Frissítjük a mezőket
        existingEntity.setNev(dto.getNev());
        existingEntity.setLeiras(dto.getLeiras());

        // Elmentjük a módosított entitást
        KategoriaEntity updatedEntity = kategoriaRepository.save(existingEntity);
        return kategoriaMapper.toDto(updatedEntity);
    }

    @Override
    public void deleteById(Long id) {
        if (!kategoriaRepository.existsById(id)) {
            throw new RuntimeException("Nem törölhető, mert a kategória nem található ezzel az ID-val: " + id);
        }
        kategoriaRepository.deleteById(id);
    }
}
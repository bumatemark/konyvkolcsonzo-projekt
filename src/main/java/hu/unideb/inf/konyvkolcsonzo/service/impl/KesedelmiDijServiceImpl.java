package hu.unideb.inf.konyvkolcsonzo.service.impl;

import hu.unideb.inf.konyvkolcsonzo.data.entity.KesedelmiDijEntity;
import hu.unideb.inf.konyvkolcsonzo.data.entity.KolcsonzesEntity;
import hu.unideb.inf.konyvkolcsonzo.data.repository.KesedelmiDijRepository;
import hu.unideb.inf.konyvkolcsonzo.data.repository.KolcsonzesRepository;
import hu.unideb.inf.konyvkolcsonzo.service.KesedelmiDijService;
import hu.unideb.inf.konyvkolcsonzo.service.dto.KesedelmiDijDisplayDto;
import hu.unideb.inf.konyvkolcsonzo.service.dto.KesedelmiDijSaveDto;
import hu.unideb.inf.konyvkolcsonzo.service.mapper.KesedelmiDijMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class KesedelmiDijServiceImpl implements KesedelmiDijService {

    private final KesedelmiDijRepository kesedelmiDijRepository;
    private final KolcsonzesRepository kolcsonzesRepository;
    private final KesedelmiDijMapper kesedelmiDijMapper;

    @Override
    public KesedelmiDijDisplayDto save(KesedelmiDijSaveDto dto) {
        KolcsonzesEntity kolcsonzes = kolcsonzesRepository.findById(dto.getKolcsonzesId())
                .orElseThrow(() -> new RuntimeException("A kölcsönzés nem található ezzel az ID-val: " + dto.getKolcsonzesId()));

        KesedelmiDijEntity entity = kesedelmiDijMapper.toEntity(dto);
        entity.setKolcsonzes(kolcsonzes);

        if (entity.getKifizetve() == null) {
            entity.setKifizetve(false);
        }

        KesedelmiDijEntity saved = kesedelmiDijRepository.save(entity);
        return kesedelmiDijMapper.toDisplayDto(saved);
    }

    @Override
    public List<KesedelmiDijDisplayDto> findAll() {
        return kesedelmiDijMapper.toDisplayDtos(kesedelmiDijRepository.findAll());
    }

    @Override
    public KesedelmiDijDisplayDto findById(Long id) {
        KesedelmiDijEntity entity = kesedelmiDijRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("A késedelmi díj nem található ezzel az ID-val: " + id));
        return kesedelmiDijMapper.toDisplayDto(entity);
    }

    @Override
    public KesedelmiDijDisplayDto befizet(Long id) {
        KesedelmiDijEntity entity = kesedelmiDijRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("A késedelmi díj nem található ezzel az ID-val: " + id));

        entity.setKifizetve(true);
        KesedelmiDijEntity updated = kesedelmiDijRepository.save(entity);
        return kesedelmiDijMapper.toDisplayDto(updated);
    }

    @Override
    public void deleteById(Long id) {
        if (!kesedelmiDijRepository.existsById(id)) {
            throw new RuntimeException("Nem törölhető, mert a késedelmi díj nem található ezzel az ID-val: " + id);
        }
        kesedelmiDijRepository.deleteById(id);
    }
}
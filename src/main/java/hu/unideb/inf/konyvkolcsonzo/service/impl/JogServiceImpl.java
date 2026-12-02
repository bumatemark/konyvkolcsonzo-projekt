package hu.unideb.inf.konyvkolcsonzo.service.impl;

import hu.unideb.inf.konyvkolcsonzo.data.entity.JogEntity;
import hu.unideb.inf.konyvkolcsonzo.data.repository.JogRepository;
import hu.unideb.inf.konyvkolcsonzo.service.JogService;
import hu.unideb.inf.konyvkolcsonzo.service.dto.JogDto;
import hu.unideb.inf.konyvkolcsonzo.service.mapper.JogMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class JogServiceImpl implements JogService {

    private final JogRepository jogRepository;
    private final JogMapper jogMapper;

    @Override
    public JogDto save(JogDto dto) {
        JogEntity entity = jogMapper.toEntity(dto);
        JogEntity savedEntity = jogRepository.save(entity);
        return jogMapper.toDto(savedEntity);
    }

    @Override
    public List<JogDto> findAll() {
        return jogMapper.toDtos(jogRepository.findAll());
    }

    @Override
    public JogDto findById(Long id) {
        JogEntity entity = jogRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("A jogosultság nem található ezzel az ID-val: " + id));
        return jogMapper.toDto(entity);
    }

    @Override
    public JogDto update(Long id, JogDto dto) {
        JogEntity existing = jogRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("A jogosultság nem található ezzel az ID-val: " + id));

        existing.setMegnevezes(dto.getMegnevezes());

        JogEntity updated = jogRepository.save(existing);
        return jogMapper.toDto(updated);
    }

    @Override
    public void deleteById(Long id) {
        if (!jogRepository.existsById(id)) {
            throw new RuntimeException("Nem törölhető, mert a jogosultság nem található ezzel az ID-val: " + id);
        }
        jogRepository.deleteById(id);
    }
}
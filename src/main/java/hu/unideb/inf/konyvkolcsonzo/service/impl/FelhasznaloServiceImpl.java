package hu.unideb.inf.konyvkolcsonzo.service.impl;

import hu.unideb.inf.konyvkolcsonzo.data.entity.FelhasznaloEntity;
import hu.unideb.inf.konyvkolcsonzo.data.entity.JogEntity;
import hu.unideb.inf.konyvkolcsonzo.data.repository.FelhasznaloRepository;
import hu.unideb.inf.konyvkolcsonzo.data.repository.JogRepository;
import hu.unideb.inf.konyvkolcsonzo.service.FelhasznaloService;
import hu.unideb.inf.konyvkolcsonzo.service.dto.FelhasznaloDisplayDto;
import hu.unideb.inf.konyvkolcsonzo.service.dto.FelhasznaloSaveDto;
import hu.unideb.inf.konyvkolcsonzo.service.mapper.FelhasznaloMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class FelhasznaloServiceImpl implements FelhasznaloService {

    private final FelhasznaloRepository felhasznaloRepository;
    private final JogRepository jogRepository;
    private final FelhasznaloMapper felhasznaloMapper;
    private final PasswordEncoder passwordEncoder;

    @Override
    public FelhasznaloDisplayDto save(FelhasznaloSaveDto dto) {
        FelhasznaloEntity entity = felhasznaloMapper.toEntity(dto);
        entity.setJelszo(passwordEncoder.encode(dto.getJelszo()));
        JogEntity userJog = jogRepository.findByMegnevezes("ROLE_USER")
                .orElseGet(() -> {
                    JogEntity ujJog = new JogEntity();
                    ujJog.setMegnevezes("ROLE_USER");
                    return jogRepository.save(ujJog);
                });

        entity.setJogok(new HashSet<>(Set.of(userJog)));

        FelhasznaloEntity saved = felhasznaloRepository.save(entity);
        return felhasznaloMapper.toDisplayDto(saved);
    }

    @Override
    public List<FelhasznaloDisplayDto> findAll() {
        return felhasznaloMapper.toDisplayDtos(felhasznaloRepository.findAll());
    }

    @Override
    public FelhasznaloDisplayDto findById(Long id) {
        FelhasznaloEntity entity = felhasznaloRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("A felhasználó nem található ezzel az ID-val: " + id));
        return felhasznaloMapper.toDisplayDto(entity);
    }

    @Override
    public FelhasznaloDisplayDto update(Long id, FelhasznaloSaveDto dto) {
        FelhasznaloEntity existing = felhasznaloRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("A felhasználó nem található ezzel az ID-val: " + id));

        existing.setFelhasznalonev(dto.getFelhasznalonev());
        existing.setEmail(dto.getEmail());
        if (dto.getJelszo() != null && !dto.getJelszo().isBlank()) {
            existing.setJelszo(dto.getJelszo());
        }

        FelhasznaloEntity updated = felhasznaloRepository.save(existing);
        return felhasznaloMapper.toDisplayDto(updated);
    }

    @Override
    public void deleteById(Long id) {
        if (!felhasznaloRepository.existsById(id)) {
            throw new RuntimeException("Nem törölhető, mert a felhasználó nem található ezzel az ID-val: " + id);
        }
        felhasznaloRepository.deleteById(id);
    }
}
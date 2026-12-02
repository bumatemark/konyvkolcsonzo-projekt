package hu.unideb.inf.konyvkolcsonzo.service;

import hu.unideb.inf.konyvkolcsonzo.service.dto.JogDto;
import java.util.List;

public interface JogService {

    JogDto save(JogDto dto);

    List<JogDto> findAll();

    JogDto findById(Long id);

    JogDto update(Long id, JogDto dto);

    void deleteById(Long id);
}
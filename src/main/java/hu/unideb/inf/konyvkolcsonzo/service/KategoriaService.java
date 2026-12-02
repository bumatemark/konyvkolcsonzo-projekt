package hu.unideb.inf.konyvkolcsonzo.service;

import hu.unideb.inf.konyvkolcsonzo.service.dto.KategoriaDto;
import java.util.List;

public interface KategoriaService {

    KategoriaDto save(KategoriaDto dto);

    List<KategoriaDto> findAll();

    KategoriaDto findById(Long id);

    KategoriaDto update(Long id, KategoriaDto dto);

    void deleteById(Long id);
}
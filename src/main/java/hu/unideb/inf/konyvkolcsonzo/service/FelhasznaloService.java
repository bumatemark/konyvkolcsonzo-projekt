package hu.unideb.inf.konyvkolcsonzo.service;

import hu.unideb.inf.konyvkolcsonzo.service.dto.FelhasznaloDisplayDto;
import hu.unideb.inf.konyvkolcsonzo.service.dto.FelhasznaloSaveDto;
import java.util.List;

public interface FelhasznaloService {

    FelhasznaloDisplayDto save(FelhasznaloSaveDto dto);

    List<FelhasznaloDisplayDto> findAll();

    FelhasznaloDisplayDto findById(Long id);

    FelhasznaloDisplayDto update(Long id, FelhasznaloSaveDto dto);

    void deleteById(Long id);
}
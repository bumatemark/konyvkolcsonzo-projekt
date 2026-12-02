package hu.unideb.inf.konyvkolcsonzo.service;

import hu.unideb.inf.konyvkolcsonzo.service.dto.KonyvDisplayDto;
import hu.unideb.inf.konyvkolcsonzo.service.dto.KonyvSaveDto;

import java.util.List;

public interface KonyvService {

    KonyvDisplayDto save(KonyvSaveDto dto);

    List<KonyvDisplayDto> findAll();

    KonyvDisplayDto findById(Long id);

    KonyvDisplayDto update(Long id, KonyvSaveDto dto);

    void deleteById(Long id);
}
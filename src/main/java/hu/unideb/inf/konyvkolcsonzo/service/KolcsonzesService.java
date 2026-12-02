package hu.unideb.inf.konyvkolcsonzo.service;

import hu.unideb.inf.konyvkolcsonzo.service.dto.KolcsonzesDisplayDto;
import hu.unideb.inf.konyvkolcsonzo.service.dto.KolcsonzesSaveDto;
import java.util.List;

public interface KolcsonzesService {

    KolcsonzesDisplayDto save(KolcsonzesSaveDto dto);

    List<KolcsonzesDisplayDto> findAll();

    KolcsonzesDisplayDto findById(Long id);

    KolcsonzesDisplayDto visszahoz(Long id);

    void deleteById(Long id);
}
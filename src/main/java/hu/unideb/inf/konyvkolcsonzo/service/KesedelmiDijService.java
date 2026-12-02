package hu.unideb.inf.konyvkolcsonzo.service;

import hu.unideb.inf.konyvkolcsonzo.service.dto.KesedelmiDijDisplayDto;
import hu.unideb.inf.konyvkolcsonzo.service.dto.KesedelmiDijSaveDto;
import java.util.List;

public interface KesedelmiDijService {

    KesedelmiDijDisplayDto save(KesedelmiDijSaveDto dto);

    List<KesedelmiDijDisplayDto> findAll();

    KesedelmiDijDisplayDto findById(Long id);

    KesedelmiDijDisplayDto befizet(Long id);

    void deleteById(Long id);
}
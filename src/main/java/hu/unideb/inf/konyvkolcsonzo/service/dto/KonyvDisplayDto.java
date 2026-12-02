package hu.unideb.inf.konyvkolcsonzo.service.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class KonyvDisplayDto {
    private Long id;
    private String megnevezes;
    private String azonositoKod;
    private String statusz;
    private Long kategoriaId;
    private String kategoriaNev;
}
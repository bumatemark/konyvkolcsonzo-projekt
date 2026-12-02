package hu.unideb.inf.konyvkolcsonzo.service.dto;

import lombok.*;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class KolcsonzesDisplayDto {
    private Long id;
    private Long felhasznaloId;
    private String felhasznalonev;
    private Long konyvId;
    private String konyvMegnevezes;
    private LocalDate kolcsonzesDatuma;
    private LocalDate tervezettVisszahozatal;
    private LocalDate tenylegesVisszahozatal;
    private String statusz;
}
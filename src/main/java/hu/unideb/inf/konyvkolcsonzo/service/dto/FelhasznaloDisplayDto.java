package hu.unideb.inf.konyvkolcsonzo.service.dto;

import lombok.*;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FelhasznaloDisplayDto {
    private Long id;
    private String felhasznalonev;
    private String email;
    private Boolean aktiv;
    private List<String> jogok;
}
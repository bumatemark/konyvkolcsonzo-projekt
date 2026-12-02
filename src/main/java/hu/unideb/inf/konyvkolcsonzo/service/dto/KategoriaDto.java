package hu.unideb.inf.konyvkolcsonzo.service.dto;

import lombok.*;
import jakarta.validation.constraints.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class KategoriaDto {
    private Long id;

    @NotBlank(message = "A kategória neve nem lehet üres!")
    private String nev;

    private String leiras;
}
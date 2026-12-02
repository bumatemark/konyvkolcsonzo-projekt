package hu.unideb.inf.konyvkolcsonzo.service.dto;

import lombok.*;
import jakarta.validation.constraints.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class KonyvSaveDto {
    @NotBlank(message = "A könyv megnevezése/címe kötelező!")
    private String megnevezes;

    @NotBlank(message = "Az azonosító kód megadása kötelező!")
    private String azonositoKod;

    private String statusz;

    @NotNull(message = "A kategória ID nem lehet null!")
    private Long kategoriaId;
}
package hu.unideb.inf.konyvkolcsonzo.service.dto;

import lombok.*;
import jakarta.validation.constraints.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class JogDto {
    private Long id;

    @NotBlank(message = "A jogosultság megnevezése kötelező!")
    private String megnevezes;
}
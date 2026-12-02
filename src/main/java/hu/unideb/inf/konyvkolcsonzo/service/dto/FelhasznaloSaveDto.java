package hu.unideb.inf.konyvkolcsonzo.service.dto;

import lombok.*;
import jakarta.validation.constraints.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class FelhasznaloSaveDto {
    @NotBlank(message = "A felhasználónév kötelező!")
    private String felhasznalonev;

    @NotBlank(message = "Az e-mail cím kötelező!")
    @Email(message = "Érvénytelen e-mail formátum!")
    private String email;

    @NotBlank(message = "A jelszó kötelező!")
    @Size(min = 6, message = "A jelszónak legalább 6 karakterből kell állnia!")
    private String jelszo;
}
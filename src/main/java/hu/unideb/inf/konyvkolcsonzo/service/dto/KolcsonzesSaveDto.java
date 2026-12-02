package hu.unideb.inf.konyvkolcsonzo.service.dto;

import lombok.*;
import jakarta.validation.constraints.*;
import java.time.LocalDate;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class KolcsonzesSaveDto {
    @NotNull(message = "A felhasználó ID kötelező!")
    private Long felhasznaloId;

    @NotNull(message = "A könyv ID kötelező!")
    private Long konyvId;

    @FutureOrPresent(message = "A tervezett visszahozatal csak mai vagy jövőbeli dátum lehet!")
    private LocalDate tervezettVisszahozatal;
}
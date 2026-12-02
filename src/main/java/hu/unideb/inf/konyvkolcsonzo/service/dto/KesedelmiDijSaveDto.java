package hu.unideb.inf.konyvkolcsonzo.service.dto;

import lombok.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class KesedelmiDijSaveDto {
    @NotNull(message = "A kölcsönzés ID kötelező!")
    private Long kolcsonzesId;

    @NotNull(message = "A késedelmi díj összege kötelező!")
    @Positive(message = "Az összegnek nagyobbnak kell lennie nullánál!")
    private BigDecimal osszeg;

    private Boolean kifizetve;
}
package hu.unideb.inf.konyvkolcsonzo.service.dto;

import lombok.*;
import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class KesedelmiDijDisplayDto {
    private Long id;
    private Long kolcsonzesId;
    private BigDecimal osszeg;
    private Boolean kifizetve;
}
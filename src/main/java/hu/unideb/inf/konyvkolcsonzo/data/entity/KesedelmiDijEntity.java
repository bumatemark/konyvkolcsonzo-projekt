package hu.unideb.inf.konyvkolcsonzo.data.entity;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;

@Entity
@Table(name = "kesedelmi_dij")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class KesedelmiDijEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "osszeg", nullable = false)
    private BigDecimal osszeg;

    @Column(name = "kifizetve", nullable = false)
    private Boolean kifizetve = false;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "kolcsonzes_id", nullable = false, unique = true)
    private KolcsonzesEntity kolcsonzes;
}
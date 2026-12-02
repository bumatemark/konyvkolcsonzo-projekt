package hu.unideb.inf.konyvkolcsonzo.data.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name = "kolcsonzes")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class KolcsonzesEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "kolcsonzes_datuma", nullable = false)
    private LocalDate kolcsonzesDatuma;

    @Column(name = "tervezett_visszahozatal", nullable = false)
    private LocalDate tervezettVisszahozatal;

    @Column(name = "tenyleges_visszahozatal")
    private LocalDate tenylegesVisszahozatal;

    @Column(name = "statusz", nullable = false)
    private String statusz;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "felhasznalo_id", nullable = false)
    private FelhasznaloEntity felhasznalo;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "konyv_id", nullable = false)
    private KonyvEntity konyv;

    @OneToOne(mappedBy = "kolcsonzes", cascade = CascadeType.ALL)
    private KesedelmiDijEntity kesedelmiDij;
}
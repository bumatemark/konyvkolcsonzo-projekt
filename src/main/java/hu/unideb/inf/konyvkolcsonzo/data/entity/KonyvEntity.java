package hu.unideb.inf.konyvkolcsonzo.data.entity;

import jakarta.persistence.*;
import lombok.*;
import java.util.List;

@Entity
@Table(name = "konyv")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class KonyvEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "megnevezes", nullable = false)
    private String megnevezes;

    @Column(name = "azonosito_kod", nullable = false, unique = true)
    private String azonositoKod;

    @Column(name = "statusz", nullable = false)
    private String statusz; // pl. SZABAD, KIKOLCSONZOTT

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "kategoria_id", nullable = false)
    private KategoriaEntity kategoria;

    @OneToMany(mappedBy = "konyv")
    private List<KolcsonzesEntity> kolcsonzesek;
}
package hu.unideb.inf.konyvkolcsonzo.data.entity;

import jakarta.persistence.*;
import lombok.*;
import java.util.List;

@Entity
@Table(name = "kategoria")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class KategoriaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nev", nullable = false, unique = true)
    private String nev; // pl. Laptopok, Szakkönyvek

    @Column(name = "leiras")
    private String leiras;

    @OneToMany(mappedBy = "kategoria")
    private List<KonyvEntity> konyvek;
}
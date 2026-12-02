package hu.unideb.inf.konyvkolcsonzo.data.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "jog")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class JogEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "megnevezes", nullable = false, unique = true)
    private String megnevezes; // pl. ROLE_USER, ROLE_ADMIN
}
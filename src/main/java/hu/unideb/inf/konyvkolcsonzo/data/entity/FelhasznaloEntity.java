package hu.unideb.inf.konyvkolcsonzo.data.entity;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Entity
@Table(name = "felhasznalo")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class FelhasznaloEntity implements UserDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "felhasznalonev", nullable = false, unique = true)
    private String felhasznalonev;

    @Column(name = "email", nullable = false, unique = true)
    private String email;

    @Column(name = "jelszo", nullable = false)
    private String jelszo;

    @Column(name = "aktiv", nullable = false)
    private Boolean aktiv = true;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "felhasznalo_jogok",
            joinColumns = @JoinColumn(name = "felhasznalo_id"),
            inverseJoinColumns = @JoinColumn(name = "jog_id")
    )
    private Set<JogEntity> jogok;

    @OneToMany(mappedBy = "felhasznalo")
    private List<KolcsonzesEntity> kolcsonzesek;

    // =========================================================
    // --- Spring Security UserDetails kötelező metódusai ---
    // =========================================================

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        if (jogok == null) return List.of();

        return jogok.stream()
                .map(jog -> new SimpleGrantedAuthority(jog.getMegnevezes()))
                .collect(Collectors.toList());
    }

    @Override
    public String getPassword() {
        return this.jelszo;
    }

    @Override
    public String getUsername() {
        return this.felhasznalonev;
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return this.aktiv != null ? this.aktiv : false;
    }
}
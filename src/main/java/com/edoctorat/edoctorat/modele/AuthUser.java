package com.edoctorat.edoctorat.modele;

import java.util.List;
import java.util.ArrayList;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

@Entity
@Table(name = "auth_user")
public class AuthUser implements UserDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, length = 128)
    private String password;

    @Column(name = "last_login")
    private LocalDateTime lastLogin;

    @Column(name = "is_superuser", nullable = false)
    private Boolean isSuperuser;

    @Column(nullable = false, unique = true, length = 150)
    private String username;

    @Column(name = "message")
    private String message;

    @Column(name = "first_name", nullable = false, length = 150)
    private String firstName;

    @Column(name = "last_name", nullable = false, length = 150)
    private String lastName;

    @Column(nullable = false, length = 254)
    private String email;

    @Column(name = "is_staff", nullable = false)
    private Boolean isStaff;

    @Column(name = "is_active", nullable = false)
    private Boolean isActive;

    @Column(name = "date_joined", nullable = false)
    private LocalDateTime dateJoined;

    @OneToMany(mappedBy = "user")
    private List<Candidat> candidats = new ArrayList<>();

    @OneToMany(mappedBy = "user")
    private List<Professeur> professeurs = new ArrayList<>();

    @OneToMany(mappedBy = "user")
    private List<AuthUserGroup> groupes = new ArrayList<>();

    @OneToMany(mappedBy = "user")
    private List<AuthUserPermission> permissions = new ArrayList<>();

    public AuthUser() {
    }

    public AuthUser(String username, String password, String message) {
        this.username = username;
        this.password = password;
        this.message = message;
        firstName = "";
        lastName = "";
        email = "";
        isSuperuser = false;
        isStaff = false;
        isActive = true;
        dateJoined = LocalDateTime.now();
    }

    @Override
    public String getUsername() {
        return username;
    }

    @Override
    public String getPassword() {
        return password;
    }

    public String getMessage() {
        return message;
    }

    @Override
    public boolean isEnabled() {
        return Boolean.TRUE.equals(isActive);
    }

    @Override
    public List<GrantedAuthority> getAuthorities() {
        List<GrantedAuthority> authorities = new ArrayList<>();
        for (AuthUserGroup membership : groupes) {
            String name = membership.getGroup().getName();
            String authority = name.startsWith("ROLE_") ? name : "ROLE_" + name;
            authorities.add(new SimpleGrantedAuthority(authority));
        }
        return authorities;
    }
}

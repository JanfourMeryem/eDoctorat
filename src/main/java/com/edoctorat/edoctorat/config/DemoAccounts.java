package com.edoctorat.edoctorat.config;

import com.edoctorat.edoctorat.modele.AuthGroup;
import com.edoctorat.edoctorat.modele.AuthUser;
import com.edoctorat.edoctorat.modele.AuthUserGroup;
import com.edoctorat.edoctorat.repository.AuthGroupRepository;
import com.edoctorat.edoctorat.repository.AuthUserRepository;
import jakarta.persistence.EntityManager;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class DemoAccounts implements CommandLineRunner {

    private final AuthUserRepository users;
    private final AuthGroupRepository groups;
    private final EntityManager entityManager;
    private final String userPassword;
    private final String adminPassword;

    public DemoAccounts(AuthUserRepository users, AuthGroupRepository groups,
                        EntityManager entityManager,
                        @Value("${SECURITY_PASSWORD:}") String userPassword,
                        @Value("${SECURITY_ADMIN_PASSWORD:}") String adminPassword) {
        this.users = users;
        this.groups = groups;
        this.entityManager = entityManager;
        this.userPassword = userPassword;
        this.adminPassword = adminPassword;
    }

    @Override
    @Transactional
    public void run(String... args) {
        createUser("user", "USER", "Bienvenue dans eDoctorat.", userPassword);
        createUser("admin", "ADMIN", "Bienvenue dans l’espace d’administration.", adminPassword);
    }

    private void createUser(String username, String role, String message, String password) {
        if (password.isBlank() || users.findByUsername(username).isPresent()) {
            return;
        }
        AuthGroup group = groups.findFirstByName(role)
            .orElseGet(() -> groups.save(new AuthGroup(role)));
        String hash = "{bcrypt}" + new BCryptPasswordEncoder().encode(password);
        AuthUser user = users.save(new AuthUser(username, hash, message));
        entityManager.persist(new AuthUserGroup(user, group));
    }
}

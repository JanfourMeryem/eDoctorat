package com.edoctorat.edoctorat.repository;

import com.edoctorat.edoctorat.modele.AuthUser;
import java.util.Optional;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AuthUserRepository extends JpaRepository<AuthUser, Integer> {

    @EntityGraph(attributePaths = {"groupes", "groupes.group"})
    Optional<AuthUser> findByUsername(String username);
}

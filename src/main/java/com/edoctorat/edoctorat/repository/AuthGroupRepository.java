package com.edoctorat.edoctorat.repository;

import com.edoctorat.edoctorat.modele.AuthGroup;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AuthGroupRepository extends JpaRepository<AuthGroup, Integer> {

    Optional<AuthGroup> findFirstByName(String name);
}

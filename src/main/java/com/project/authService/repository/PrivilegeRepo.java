package com.project.authService.repository;

import com.project.authService.model.Privilege;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PrivilegeRepo extends JpaRepository<Privilege,Long> {
    Optional<Privilege> findByName(String name);
}

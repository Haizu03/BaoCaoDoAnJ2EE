package com.ume.petsalon.repository;

import com.ume.petsalon.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);

    boolean existsByEmail(String email);

    Optional<User> findByRefreshToken(String refreshToken);

    Page<User> findByFullNameContainingIgnoreCase(String name, Pageable pageable);

    long countByIsActiveTrue();

    long countByRole(User.Role role);
}

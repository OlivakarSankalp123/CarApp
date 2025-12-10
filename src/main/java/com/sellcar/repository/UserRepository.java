package com.sellcar.repository;

import com.sellcar.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    boolean existsByUsername(String username);

    boolean existsByEmail(String email);

    boolean existsByMobile(String mobile);

    Optional<User> findByUsername(String username);

    Optional<User> findByMobile(String mobileNumber);

    Optional<User> findByEmail(String email);
}
package com.camilomathias.authservice.Repository;

import com.camilomathias.authservice.User.UserAuth;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository
        extends JpaRepository<UserAuth, Long> {

    Optional<UserAuth> findByUsername(String username);
}
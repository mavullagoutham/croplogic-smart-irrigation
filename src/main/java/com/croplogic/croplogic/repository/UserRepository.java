package com.croplogic.croplogic.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import com.croplogic.croplogic.model.User;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
}
package com.matheus.comitiva.user.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.matheus.comitiva.user.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
    boolean existsByTelephone(String telephone);

    Optional<User> findByTelephone(String telephone);
}
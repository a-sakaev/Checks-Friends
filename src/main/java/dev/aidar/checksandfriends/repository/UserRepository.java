package dev.aidar.checksandfriends.repository;

import dev.aidar.checksandfriends.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByTgId(Long tgId);
    boolean existsByTgId(Long tgId);
}

package com.stackjab.forohub.entity.user.repository;

import com.stackjab.forohub.entity.user.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepo extends JpaRepository<User, Long> {

    Optional<User> findByUsername(String username);
    Page<User> findAllByEnabledTrue(Pageable pageable);
    User getReferenceById(Long id);
    Page<User> findAll(Pageable pageable);
    User getReferenceByUsername(String username);
    boolean existsByUsername(String username);
}

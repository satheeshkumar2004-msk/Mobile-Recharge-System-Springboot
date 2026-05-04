package com.mobilerecharge.repository;

import com.mobilerecharge.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * UserRepository — replaces FileHandler's user read/write logic.
 * Spring Data JPA generates all CRUD operations automatically.
 */
@Repository
public interface UserRepository extends JpaRepository<User, String> {

    // Replaces: userMap.containsKey(phoneNumber) & userMap.get(phoneNumber)
    Optional<User> findByPhoneNumber(String phoneNumber);

    // Replaces: users.size() for ID generation
    boolean existsByPhoneNumber(String phoneNumber);

    // Count all users (used to generate next user ID, same as original)
    long count();
}

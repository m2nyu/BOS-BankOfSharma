// UserRepository.java
package com.abhimanyu.banking_api; // Make sure this package name matches yours

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

// We extend JpaRepository<EntityType, PrimaryKeyType>
public interface UserRepository extends JpaRepository<User, Integer> {

    // Spring Data JPA is smart.
    // By just declaring this method, Spring will automatically write
    // the SQL query: "SELECT * FROM users WHERE username = ?"
    Optional<User> findByUsername(String username);

    // We also get methods like .save(), .findById(), .findAll(), .delete() for free!
}
// AccountRepository.java
package com.abhimanyu.banking_api; // Make sure this package name matches yours

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface AccountRepository extends JpaRepository<Account, Integer> {

    // Spring will auto-generate the query: "SELECT * FROM accounts WHERE user_id = ?"
    Optional<Account> findByUserId(int userId);
}
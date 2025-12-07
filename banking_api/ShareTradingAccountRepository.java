package com.abhimanyu.banking_api;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ShareTradingAccountRepository extends JpaRepository<ShareTradingAccount, Integer> {

    // This will find all trading accounts for a main account
    List<ShareTradingAccount> findByAccountId(int accountId);

    // --- NEW METHOD ---
    // This guarantees we get the list in a stable order (by ID, ascending)
    List<ShareTradingAccount> findByAccountIdOrderByTradingAccountIdAsc(int accountId);
    // --- END NEW METHOD ---

    // This will check if a trading account number already exists
    Optional<ShareTradingAccount> findByTradingAccountNumber(String tradingAccountNumber);

}
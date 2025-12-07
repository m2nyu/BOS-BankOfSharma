package com.abhimanyu.banking_api;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FixedDepositRepository extends JpaRepository<FixedDeposit, Integer> {

    // This is a custom method we'll need.
    // Spring will automatically create the code to find a list of
    // all fixed deposits that belong to a specific accountId.
    List<FixedDeposit> findByAccountId(int accountId);

}
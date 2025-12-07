package com.abhimanyu.banking_api;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SavingsGoalRepository extends JpaRepository<SavingsGoal, Integer> {

    // This is a custom method Spring will auto-create for us.
    // It will find all goals belonging to a specific account.
    List<SavingsGoal> findByAccountId(int accountId);

}
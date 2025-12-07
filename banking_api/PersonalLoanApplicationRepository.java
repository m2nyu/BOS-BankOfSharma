package com.abhimanyu.banking_api;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PersonalLoanApplicationRepository extends JpaRepository<PersonalLoanApplication, Integer> {

    // This is a custom method Spring will auto-create for us.
    // It will find all loan applications belonging to a specific account.
    List<PersonalLoanApplication> findByAccountId(int accountId);

}
package com.abhimanyu.banking_api;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

// @Repository tells Spring this is a database tool
@Repository
public interface CardApplicationRepository extends JpaRepository<CardApplication, Integer> {

    // That's it!
    // Spring Data JPA automatically gives us methods like:
    // save(), findById(), findAll(), delete()
    // We don't have to write any code here.

}
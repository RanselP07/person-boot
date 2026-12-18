package com.pluralsight.personboot;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PersonRepository extends JpaRepository<Person, Long> {
    // Query Method
    List<Person> findByAgeGreaterThanEqual(int age);
    boolean existsByName(String name);
}
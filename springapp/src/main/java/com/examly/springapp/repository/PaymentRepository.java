package com.examly.springapp.repository;

import org.springframework.stereotype.Repository;

import jakarta.persistence.Entity;

@Repository
public class PaymentRepository extends JpaRepository<Entity,Integer> {
    
}

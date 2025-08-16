package com.hrd.spring_data_jpa_homework.repository;

import com.hrd.spring_data_jpa_homework.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CustomerRepository extends JpaRepository<Customer,Long> {
}

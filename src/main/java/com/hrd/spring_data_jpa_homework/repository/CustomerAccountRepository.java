package com.hrd.spring_data_jpa_homework.repository;

import com.hrd.spring_data_jpa_homework.entity.CustomerAccount;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CustomerAccountRepository extends JpaRepository<CustomerAccount, Long> {
    boolean existsByUsername(String username);
}

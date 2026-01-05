package com.swapnilprojects.accounts.repository;

import com.swapnilprojects.accounts.entity.Accounts;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;

public interface AccountsRepository extends JpaRepository<Accounts, Long> {
     Accounts findByCustomerId(Long customerId);

     @Transactional
     @Modifying
     void deleteByCustomerId(Long customerId);
}

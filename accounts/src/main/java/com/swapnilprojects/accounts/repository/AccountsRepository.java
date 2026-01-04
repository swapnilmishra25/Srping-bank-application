package com.swapnilprojects.accounts.repository;

import com.swapnilprojects.accounts.entity.Accounts;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountsRepository extends JpaRepository<Accounts, Long> {
     Accounts findByCustomerId(Long customerId);
}

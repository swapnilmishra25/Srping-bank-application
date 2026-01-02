package com.swapnilprojects.accounts.service.impl;

import com.swapnilprojects.accounts.dto.CustomerDto;
import com.swapnilprojects.accounts.repository.AccountsRepository;
import com.swapnilprojects.accounts.repository.CustomerRepository;
import com.swapnilprojects.accounts.service.IAccountService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class AccountServiceImpl implements IAccountService {

    private final AccountsRepository accountsRepository;
    private final CustomerRepository customerRepository;

    /**
     * @param customerDto - CustomerDto Object
     *
     */
    @Override
    public void createAcount(CustomerDto customerDto) {

    }
}

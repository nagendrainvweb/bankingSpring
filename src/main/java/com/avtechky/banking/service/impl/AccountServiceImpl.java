package com.avtechky.banking.service.impl;

import com.avtechky.banking.data.AccountDto;
import com.avtechky.banking.entity.Account;
import com.avtechky.banking.mapper.AccountMapper;
import com.avtechky.banking.repository.AccountRepository;
import com.avtechky.banking.service.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AccountServiceImpl implements AccountService {

    @Autowired
    private AccountRepository accountRepository;

    @Override
    public AccountDto createAccount(AccountDto accountDto) {
        Account entity = AccountMapper.mapToEntity(accountDto);
        Account savedAccount  = accountRepository.save(entity);
        return AccountMapper.mapToDto(savedAccount);
    }
}

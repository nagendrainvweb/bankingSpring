package com.avtechky.banking.service;

import com.avtechky.banking.data.AccountDto;
import com.avtechky.banking.entity.Account;

public interface AccountService {

    public AccountDto createAccount(AccountDto account);
}

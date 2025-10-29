package com.avtechky.banking.mapper;

import com.avtechky.banking.data.AccountDto;
import com.avtechky.banking.entity.Account;

public class AccountMapper {

    public static Account mapToEntity(AccountDto accountDto) {
        return new Account(
                accountDto.getId(),
                accountDto.getAccountHolderName(),
                accountDto.getAmount()
        );
    }

    public static AccountDto mapToDto(Account account) {
        return new AccountDto(
                account.getId(),
                account.getAccountHolderName(),
                account.getBalance()
        );
    }
}

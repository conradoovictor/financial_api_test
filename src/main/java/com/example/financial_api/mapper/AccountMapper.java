package com.example.financial_api.mapper;

import org.springframework.stereotype.Component;

import com.example.financial_api.dto.AccountRequestDTO;
import com.example.financial_api.dto.AccountResponseDTO;
import com.example.financial_api.model.entity.Account;

@Component
public class AccountMapper {

    public Account toEntity(AccountRequestDTO dto, Integer accountNumber) {
        Account account = new Account();
        account.setAccountNumber(accountNumber);
        account.setClientId(dto.getClientId());
        account.setBalance(0.0);
        account.setAccountType(dto.getAccountType());
        return account;
    }

    public AccountResponseDTO toResponse(Account account) {
        AccountResponseDTO dto = new AccountResponseDTO();
        dto.setId(account.getId());
        dto.setAccountNumber(account.getAccountNumber());
        dto.setClientId(account.getClientId());
        dto.setBalance(account.getBalance());
        dto.setAccountType(account.getAccountType());
        return dto;
    }
}


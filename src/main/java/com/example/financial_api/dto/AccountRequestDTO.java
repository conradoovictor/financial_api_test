package com.example.financial_api.dto;

import com.example.financial_api.model.enums.Type;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;


public class AccountRequestDTO {

    @NotBlank
    private String clientId;

    @NotNull
    private Type accountType;

    public String getClientId() {
        return clientId;
    }

    public void setClientId(String clientId) {
        this.clientId = clientId;
    }

    public Type getAccountType() {
        return accountType;
    }

    public void setAccountType(Type accountType) {
        this.accountType = accountType;
    } 
    
}

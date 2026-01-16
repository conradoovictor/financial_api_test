package com.example.financial_api.model.entity.enums;

import com.fasterxml.jackson.annotation.JsonCreator;

public enum AccountType {

    CORRENTE,
    DEPOSITO,
    TRANSFERENCIA;

    @JsonCreator
    public static AccountType fromString(String value) {
        return value == null ? null : AccountType.valueOf(value.toUpperCase());
    }

}
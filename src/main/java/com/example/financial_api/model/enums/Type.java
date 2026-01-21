package com.example.financial_api.model.enums;

import com.fasterxml.jackson.annotation.JsonCreator;

public enum Type {

    CORRENTE,
    DEPOSITO,
    TRANSFERENCIA;

    @JsonCreator
    public static Type fromString(String value) {
        return value == null ? null : Type.valueOf(value.toUpperCase());
    }

}
package com.example.financial_api.dto;

import java.time.Instant;

import com.example.financial_api.model.enums.Type;

public class TransactionResponseDTO {

    private String id;
    private String accOrigin;
    private String accDestiny;
    private Double value;
    private Type transactionType;
    private Instant transactionInstant;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getAccOrigin() {
        return accOrigin;
    }

    public void setAccOrigin(String accOrigin) {
        this.accOrigin = accOrigin;
    }

    public String getAccDestiny() {
        return accDestiny;
    }

    public void setAccDestiny(String accDestiny) {
        this.accDestiny = accDestiny;
    }

    public Double getValue() {
        return value;
    }

    public void setValue(Double value) {
        this.value = value;
    }

    public Type getTransactionType() {
        return transactionType;
    }

    public void setTransactionType(Type transactionType) {
        this.transactionType = transactionType;
    }

    public Instant getTransactionInstant() {
        return transactionInstant;
    }

    public void setTransactionInstant(Instant transactionInstant) {
        this.transactionInstant = transactionInstant;
    }

}

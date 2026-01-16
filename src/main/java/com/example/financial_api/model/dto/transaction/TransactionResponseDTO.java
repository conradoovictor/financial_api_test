package com.example.financial_api.model.dto.transaction;


import java.time.Instant;

import com.example.financial_api.model.entity.Transaction;
import com.example.financial_api.model.entity.enums.Type;

public class TransactionResponseDTO {

    private String id;
    private String accOrigin;
    private String accDestiny;
    private Double value;
    private Type transactionType;
    private Instant transactionInstant;

    public TransactionResponseDTO(Transaction tx) {
        this.id = tx.getId();
        this.accOrigin = tx.getAccOrigin();
        this.accDestiny = tx.getAccDestiny();
        this.value = tx.getValue();
        this.transactionType = tx.getTransactionType();
        this.transactionInstant = tx.getTransactionInstant();
    }

    public String getId() {
        return id;
    }

    public String getAccOrigin() {
        return accOrigin;
    }

    public String getAccDestiny() {
        return accDestiny;
    }

    public Double getValue() {
        return value;
    }

    public Type getTransactionType() {
        return transactionType;
    }

    public Instant getTransactionInstant() {
        return transactionInstant;
    }
}

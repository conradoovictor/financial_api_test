package com.example.financial_api.model.entity;

import java.time.Instant;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import com.example.financial_api.model.enums.Type;

@Document(collection="transactions")
public class Transaction {

    @Id
    private String id;

    private String accOrigin;
    private String accDestiny;
    private Double value;
    private Type transactionType;
    private Instant transactionInstant;

    public Transaction() {
    }

    public Transaction(String accOrigin, String accDestiny, Double value, Type transactionType,
            Instant transactionInstant) {
        this.accOrigin = accOrigin;
        this.accDestiny = accDestiny;
        this.value = value;
        this.transactionType = transactionType;
        this.transactionInstant = transactionInstant;
    }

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

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((id == null) ? 0 : id.hashCode());
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Transaction other = (Transaction) obj;
        if (id == null) {
            if (other.id != null)
                return false;
        } else if (!id.equals(other.id))
            return false;
        return true;
    }

    

}

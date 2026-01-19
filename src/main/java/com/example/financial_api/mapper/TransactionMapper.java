package com.example.financial_api.mapper;

import java.time.Instant;

import org.springframework.stereotype.Component;

import com.example.financial_api.dto.TransactionRequestDTO;
import com.example.financial_api.dto.TransactionResponseDTO;
import com.example.financial_api.model.entity.Transaction;
import com.example.financial_api.model.enums.Type;


@Component
public class TransactionMapper {

    public Transaction toEntity(TransactionRequestDTO dto) {
        return new Transaction(
            dto.getAccOrigin(),
            dto.getAccDestiny(),
            dto.getValue(),
            Type.TRANSFERENCIA,
            Instant.now()
        );
    }

    public TransactionResponseDTO toResponse(Transaction transaction) {
        TransactionResponseDTO dto = new TransactionResponseDTO();
        dto.setId(transaction.getId());
        dto.setAccOrigin(transaction.getAccOrigin());
        dto.setAccDestiny(transaction.getAccDestiny());
        dto.setValue(transaction.getValue());
        dto.setTransactionType(transaction.getTransactionType());
        dto.setTransactionInstant(transaction.getTransactionInstant());
        return dto;
    }
}

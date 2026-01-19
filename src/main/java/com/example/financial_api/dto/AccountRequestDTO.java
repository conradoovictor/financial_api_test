package com.example.financial_api.model.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import com.example.financial_api.model.entity.enums.Type;


public class AccountRequestDTO {

    @NotBlank
    private String clientId;

    @NotNull
    private Type accountType; 
}

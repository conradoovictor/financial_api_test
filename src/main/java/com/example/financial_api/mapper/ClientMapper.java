package com.example.financial_api.mapper;

import org.springframework.stereotype.Component;

import com.example.financial_api.dto.ClientRequestDTO;
import com.example.financial_api.dto.ClientResponseDTO;
import com.example.financial_api.model.entity.Client;

@Component
public class ClientMapper {

    public Client toEntity(ClientRequestDTO dto) {
        Client client = new Client();
        client.setName(dto.getName());
        client.setCpf(dto.getCpf());
        client.setBirthDate(dto.getBirthDate());
        return client;
    }

    public ClientResponseDTO toResponse(Client client) {
        ClientResponseDTO dto = new ClientResponseDTO();
        
        dto.setName(client.getName());
        dto.setCpf(client.getCpf());
        dto.setBirthDate(client.getBirthDate());
        return dto;
    }
}
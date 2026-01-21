package com.example.financial_api.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.financial_api.dto.ClientRequestDTO;
import com.example.financial_api.dto.ClientResponseDTO;
import com.example.financial_api.model.entity.Client;
import com.example.financial_api.repository.ClientRepository;

@Service
public class ClientService {

    @Autowired
    private ClientRepository clientRepository;

    public ClientResponseDTO create(ClientRequestDTO dto) {

        if (clientRepository.existsByCpf(dto.getCpf())) {
            throw new IllegalArgumentException("CPF já cadastrado");
        }

        Client client = new Client();
        client.setName(dto.getName());
        client.setCpf(dto.getCpf());
        client.setBirthDate(dto.getBirthDate());

        Client savedClient = clientRepository.save(client);

        return toResponseDTO(savedClient);
    }

    private ClientResponseDTO toResponseDTO(Client client) {
        ClientResponseDTO dto = new ClientResponseDTO();
        dto.setId(client.getId());
        dto.setName(client.getName());
        dto.setCpf(client.getCpf());
        dto.setBirthDate(client.getBirthDate());
        return dto;
    }
}

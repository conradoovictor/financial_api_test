package com.example.financial_api.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.financial_api.dto.ClientRequestDTO;
import com.example.financial_api.dto.ClientResponseDTO;
import com.example.financial_api.service.ClientService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/clients")
public class ClientController {

    @Autowired
    private ClientService clientService;

    @PostMapping
    public ResponseEntity<ClientResponseDTO> create(@Valid @RequestBody ClientRequestDTO dto) {

        ClientResponseDTO responseDTO = clientService.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(responseDTO);
    }
}

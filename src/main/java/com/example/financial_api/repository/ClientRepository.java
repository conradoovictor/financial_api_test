package com.example.financial_api.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.example.financial_api.model.entity.Client;

public interface ClientRepository extends MongoRepository<Client, String> {

    boolean existsByCpf(String cpf);

}

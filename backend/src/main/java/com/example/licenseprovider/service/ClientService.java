package com.example.licenseprovider.service;

import com.example.licenseprovider.dto.ClientDto;
import com.example.licenseprovider.models.Client;
import com.example.licenseprovider.repositories.ClientRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class ClientService {

    @Autowired
    private ClientRepository clientRepository;

    @Transactional
    public ClientDto createClient(ClientDto clientDto) {
        if (clientRepository.existsByEmail(clientDto.getEmail())) {
            throw new IllegalArgumentException("Email is already in use.");
        }

        Client client = new Client();
        BeanUtils.copyProperties(clientDto, client, "id", "clientCode", "createdAt", "updatedAt");

        client.setClientCode("CL-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase());

        Client savedClient = clientRepository.save(client);
        return mapEntityToDto(savedClient);
    }

    @Transactional(readOnly = true)
    public List<ClientDto> getAllClients() {
        return clientRepository.findAll().stream()
                .map(this::mapEntityToDto)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public ClientDto getClientById(Long id) {
        Client client = clientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Client not found with id: " + id));
        return mapEntityToDto(client);
    }

    @Transactional
    public ClientDto updateClient(Long id, ClientDto clientDto) {
        Client client = clientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Client not found with id: " + id));

        // Check if the new email is already taken by *another* client
        clientRepository.findByEmail(clientDto.getEmail()).ifPresent(existingClient -> {
            if (!existingClient.getId().equals(id)) {
                throw new IllegalArgumentException("Email is already in use by another client.");
            }
        });

        client.setFullName(clientDto.getFullName());
        client.setCompanyName(clientDto.getCompanyName());
        client.setEmail(clientDto.getEmail());
        client.setStatus(clientDto.getStatus());

        Client updatedClient = clientRepository.save(client);
        return mapEntityToDto(updatedClient);
    }

    private ClientDto mapEntityToDto(Client client) {
        ClientDto dto = new ClientDto();
        BeanUtils.copyProperties(client, dto);
        return dto;
    }
}
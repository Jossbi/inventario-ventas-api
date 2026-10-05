package com.example.inventarioventasapi.service;

import com.example.inventarioventasapi.dto.ClientRequest;
import com.example.inventarioventasapi.dto.ClientResponse;
import com.example.inventarioventasapi.entity.Client;
import com.example.inventarioventasapi.exception.BusinessException;
import com.example.inventarioventasapi.exception.ResourceNotFoundException;
import com.example.inventarioventasapi.repository.ClientRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ClientService {

    private final ClientRepository clientRepository;

    public ClientService(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }

    @Transactional(readOnly = true)
    public List<ClientResponse> findAll() {
        return clientRepository.findAll().stream().map(this::toResponse).toList();
    }

    @Transactional(readOnly = true)
    public ClientResponse findById(Long id) {
        return toResponse(findClient(id));
    }

    @Transactional
    public ClientResponse create(ClientRequest request) {
        String email = request.email().trim().toLowerCase();
        if (clientRepository.existsByEmailIgnoreCase(email)) {
            throw new BusinessException("Ya existe un cliente con el email: " + email);
        }
        Client client = new Client(request.name().trim(), email, normalize(request.phone()));
        return toResponse(clientRepository.save(client));
    }

    @Transactional
    public ClientResponse update(Long id, ClientRequest request) {
        Client client = findClient(id);
        String email = request.email().trim().toLowerCase();
        if (clientRepository.existsByEmailIgnoreCaseAndIdNot(email, id)) {
            throw new BusinessException("Ya existe otro cliente con el email: " + email);
        }
        client.setName(request.name().trim());
        client.setEmail(email);
        client.setPhone(normalize(request.phone()));
        return toResponse(clientRepository.save(client));
    }

    @Transactional
    public void delete(Long id) {
        Client client = findClient(id);
        clientRepository.delete(client);
    }

    private Client findClient(Long id) {
        return clientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cliente no encontrado: " + id));
    }

    private ClientResponse toResponse(Client client) {
        return new ClientResponse(client.getId(), client.getName(), client.getEmail(), client.getPhone());
    }

    private String normalize(String value) {
        return value == null || value.isBlank() ? null : value.trim();
    }
}

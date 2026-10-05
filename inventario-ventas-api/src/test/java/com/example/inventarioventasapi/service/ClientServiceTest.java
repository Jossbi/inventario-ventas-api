package com.example.inventarioventasapi.service;

import com.example.inventarioventasapi.dto.ClientRequest;
import com.example.inventarioventasapi.exception.BusinessException;
import com.example.inventarioventasapi.repository.ClientRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ClientServiceTest {

    @Mock
    private ClientRepository clientRepository;

    @InjectMocks
    private ClientService clientService;

    @Test
    void shouldRejectDuplicatedEmail() {
        ClientRequest request = new ClientRequest("Ana Pérez", "ana@example.com", "0999999999");
        when(clientRepository.existsByEmailIgnoreCase("ana@example.com")).thenReturn(true);

        assertThatThrownBy(() -> clientService.create(request))
                .isInstanceOf(BusinessException.class)
                .hasMessage("Ya existe un cliente con el email: ana@example.com");
    }
}

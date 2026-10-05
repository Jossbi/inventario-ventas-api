package com.example.inventarioventasapi.service;

import com.example.inventarioventasapi.dto.SaleItemRequest;
import com.example.inventarioventasapi.dto.SaleRequest;
import com.example.inventarioventasapi.entity.Client;
import com.example.inventarioventasapi.entity.Product;
import com.example.inventarioventasapi.entity.Sale;
import com.example.inventarioventasapi.repository.ClientRepository;
import com.example.inventarioventasapi.repository.ProductRepository;
import com.example.inventarioventasapi.repository.SaleRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentMatchers;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class SaleServiceAdditionalTest {

    @Mock
    private SaleRepository saleRepository;

    @Mock
    private ClientRepository clientRepository;

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private SaleService saleService;

    @Test
    void shouldNotPersistSaleWhenStockIsInsufficient() {
        Client client = new Client("Cliente", "cliente@example.com", null);
        client.setId(1L);
        Product product = new Product("Producto", null, new BigDecimal("10.00"), 0);
        product.setId(1L);

        when(clientRepository.findById(1L)).thenReturn(Optional.of(client));
        when(productRepository.findById(1L)).thenReturn(Optional.of(product));

        SaleRequest request = new SaleRequest(1L, List.of(new SaleItemRequest(1L, 1)));

        assertThatThrownBy(() -> saleService.create(request))
                .isInstanceOf(RuntimeException.class);

        verify(saleRepository, never()).save(ArgumentMatchers.any(Sale.class));
    }
}

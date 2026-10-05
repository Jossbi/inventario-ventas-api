package com.example.inventarioventasapi.service;

import com.example.inventarioventasapi.dto.SaleItemRequest;
import com.example.inventarioventasapi.dto.SaleRequest;
import com.example.inventarioventasapi.dto.SaleResponse;
import com.example.inventarioventasapi.entity.Client;
import com.example.inventarioventasapi.entity.Product;
import com.example.inventarioventasapi.entity.Sale;
import com.example.inventarioventasapi.exception.BusinessException;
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

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class SaleServiceTest {

    @Mock
    private SaleRepository saleRepository;

    @Mock
    private ClientRepository clientRepository;

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private SaleService saleService;

    @Test
    void shouldCreateSaleCalculateTotalAndReduceStock() {
        Client client = new Client("Ana Pérez", "ana@example.com", "0999999999");
        client.setId(1L);

        Product product = new Product("Teclado", "Teclado mecánico", new BigDecimal("50.00"), 10);
        product.setId(1L);

        when(clientRepository.findById(1L)).thenReturn(Optional.of(client));
        when(productRepository.findById(1L)).thenReturn(Optional.of(product));
        when(saleRepository.save(ArgumentMatchers.any(Sale.class))).thenAnswer(invocation -> {
            Sale sale = invocation.getArgument(0);
            sale.setId(1L);
            return sale;
        });

        SaleRequest request = new SaleRequest(1L, List.of(new SaleItemRequest(1L, 3)));

        SaleResponse response = saleService.create(request);

        assertThat(response.total()).isEqualByComparingTo("150.00");
        assertThat(response.items()).hasSize(1);
        assertThat(response.items().get(0).subtotal()).isEqualByComparingTo("150.00");
        assertThat(product.getStock()).isEqualTo(7);
    }

    @Test
    void shouldRejectSaleWhenStockIsInsufficient() {
        Client client = new Client("Ana Pérez", "ana@example.com", "0999999999");
        client.setId(1L);

        Product product = new Product("Mouse", "Mouse USB", new BigDecimal("20.00"), 2);
        product.setId(1L);

        when(clientRepository.findById(1L)).thenReturn(Optional.of(client));
        when(productRepository.findById(1L)).thenReturn(Optional.of(product));

        SaleRequest request = new SaleRequest(1L, List.of(new SaleItemRequest(1L, 3)));

        assertThatThrownBy(() -> saleService.create(request))
                .isInstanceOf(BusinessException.class)
                .hasMessageContaining("Stock insuficiente");

        assertThat(product.getStock()).isEqualTo(2);
    }
}

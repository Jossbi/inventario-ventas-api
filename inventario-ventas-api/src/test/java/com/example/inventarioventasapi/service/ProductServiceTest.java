package com.example.inventarioventasapi.service;

import com.example.inventarioventasapi.dto.ProductRequest;
import com.example.inventarioventasapi.dto.ProductResponse;
import com.example.inventarioventasapi.entity.Product;
import com.example.inventarioventasapi.exception.ResourceNotFoundException;
import com.example.inventarioventasapi.repository.ProductRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private ProductService productService;

    @Test
    void shouldCreateProduct() {
        ProductRequest request = new ProductRequest("Laptop", "Equipo", new BigDecimal("1250.00"), 10);
        Product saved = new Product("Laptop", "Equipo", new BigDecimal("1250.00"), 10);
        saved.setId(1L);

        when(productRepository.save(org.mockito.ArgumentMatchers.any(Product.class))).thenReturn(saved);

        ProductResponse response = productService.create(request);

        assertThat(response.id()).isEqualTo(1L);
        assertThat(response.name()).isEqualTo("Laptop");
        assertThat(response.price()).isEqualByComparingTo("1250.00");
        assertThat(response.stock()).isEqualTo(10);
    }

    @Test
    void shouldThrowWhenProductDoesNotExist() {
        when(productRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> productService.findById(99L))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessage("Producto no encontrado: 99");
    }
}

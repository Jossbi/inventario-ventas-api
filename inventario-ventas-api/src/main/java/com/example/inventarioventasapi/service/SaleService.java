package com.example.inventarioventasapi.service;

import com.example.inventarioventasapi.dto.SaleItemRequest;
import com.example.inventarioventasapi.dto.SaleItemResponse;
import com.example.inventarioventasapi.dto.SaleRequest;
import com.example.inventarioventasapi.dto.SaleResponse;
import com.example.inventarioventasapi.entity.Client;
import com.example.inventarioventasapi.entity.Product;
import com.example.inventarioventasapi.entity.Sale;
import com.example.inventarioventasapi.entity.SaleItem;
import com.example.inventarioventasapi.exception.BusinessException;
import com.example.inventarioventasapi.exception.ResourceNotFoundException;
import com.example.inventarioventasapi.repository.ClientRepository;
import com.example.inventarioventasapi.repository.ProductRepository;
import com.example.inventarioventasapi.repository.SaleRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class SaleService {

    private final SaleRepository saleRepository;
    private final ClientRepository clientRepository;
    private final ProductRepository productRepository;

    public SaleService(SaleRepository saleRepository, ClientRepository clientRepository, ProductRepository productRepository) {
        this.saleRepository = saleRepository;
        this.clientRepository = clientRepository;
        this.productRepository = productRepository;
    }

    @Transactional
    public SaleResponse create(SaleRequest request) {
        Client client = clientRepository.findById(request.clientId())
                .orElseThrow(() -> new ResourceNotFoundException("Cliente no encontrado: " + request.clientId()));

        Sale sale = new Sale();
        sale.setClient(client);
        sale.setSaleDate(LocalDateTime.now());

        BigDecimal total = BigDecimal.ZERO;

        for (SaleItemRequest itemRequest : request.items()) {
            Product product = productRepository.findById(itemRequest.productId())
                    .orElseThrow(() -> new ResourceNotFoundException("Producto no encontrado: " + itemRequest.productId()));

            if (product.getStock() < itemRequest.quantity()) {
                throw new BusinessException("Stock insuficiente para el producto " + product.getId()
                        + ". Disponible: " + product.getStock()
                        + ", solicitado: " + itemRequest.quantity());
            }

            BigDecimal subtotal = product.getPrice()
                    .multiply(BigDecimal.valueOf(itemRequest.quantity()))
                    .setScale(2, RoundingMode.HALF_UP);

            SaleItem saleItem = new SaleItem(product, itemRequest.quantity(), product.getPrice(), subtotal);
            sale.addItem(saleItem);
            product.setStock(product.getStock() - itemRequest.quantity());
            total = total.add(subtotal);
        }

        sale.setTotal(total.setScale(2, RoundingMode.HALF_UP));
        Sale saved = saleRepository.save(sale);
        return toResponse(saved);
    }

    @Transactional(readOnly = true)
    public List<SaleResponse> findAll() {
        return saleRepository.findAll().stream().map(this::toResponse).toList();
    }

    @Transactional(readOnly = true)
    public SaleResponse findById(Long id) {
        Sale sale = saleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Venta no encontrada: " + id));
        return toResponse(sale);
    }

    private SaleResponse toResponse(Sale sale) {
        List<SaleItemResponse> items = sale.getItems().stream()
                .map(item -> new SaleItemResponse(
                        item.getProduct().getId(),
                        item.getProduct().getName(),
                        item.getQuantity(),
                        item.getUnitPrice(),
                        item.getSubtotal()))
                .toList();

        return new SaleResponse(
                sale.getId(),
                sale.getClient().getId(),
                sale.getClient().getName(),
                sale.getSaleDate(),
                sale.getTotal(),
                items);
    }
}

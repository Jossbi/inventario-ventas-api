package com.example.inventarioventasapi.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public record SaleResponse(
        Long id,
        Long clientId,
        String clientName,
        LocalDateTime saleDate,
        BigDecimal total,
        List<SaleItemResponse> items
) {
}

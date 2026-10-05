package com.example.inventarioventasapi.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import java.util.List;

public record SaleRequest(
        @NotNull(message = "El clientId es obligatorio")
        Long clientId,

        @NotEmpty(message = "La venta debe contener al menos un producto")
        List<@Valid SaleItemRequest> items
) {
}

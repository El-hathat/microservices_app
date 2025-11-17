package org.msp.billingservice.dtos;

public record ProductDto(
        Long id,
        String name,
        double price,
        int quantity
) {}
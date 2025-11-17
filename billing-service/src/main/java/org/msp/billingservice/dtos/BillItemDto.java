package org.msp.billingservice.dtos;


public record BillItemDto(
        ProductDto product,
        int quantity,
        double total
) {}
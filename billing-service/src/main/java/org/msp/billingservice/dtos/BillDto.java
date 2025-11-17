package org.msp.billingservice.dtos;

import java.util.List;

public record BillDto(
        Long id,
        Long customerId,
        String customerName,
        List<BillItemDto> items,
        double total
) {}
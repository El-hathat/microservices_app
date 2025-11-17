package org.msp.billingservice.dtos;



public record CustomerDto(
        Long id,
        String name,
        String email
) {}

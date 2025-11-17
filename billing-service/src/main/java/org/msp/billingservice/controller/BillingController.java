package org.msp.billingservice.controller;

import org.msp.billingservice.dtos.BillDto;
import org.msp.billingservice.dtos.BillItemDto;
import org.msp.billingservice.dtos.CustomerDto;
import org.msp.billingservice.dtos.ProductDto;
import org.msp.billingservice.feignEntities.CustomerClient;
import org.msp.billingservice.feignEntities.ProductClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
public class BillingController {

    private final CustomerClient customerClient;
    private final ProductClient productClient;

    public BillingController(CustomerClient customerClient, ProductClient productClient) {
        this.customerClient = customerClient;
        this.productClient = productClient;
    }

    @GetMapping("/bills/{customerId}")
    public BillDto getBill(@PathVariable Long customerId) {
        CustomerDto customer = customerClient.getCustomer(customerId);
        ProductDto product = productClient.getProduct(1L); // Exemple

        BillItemDto item = new BillItemDto(product, 2, product.price() * 2);
        List<BillItemDto> items = List.of(item);

        return new BillDto(1L, customerId, customer.name(), items, item.total());
    }
}
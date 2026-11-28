package com.nacho.tpfintech.customerservice.controller;

import com.nacho.tpfintech.customerservice.dto.ProductResponseDTO;
import com.nacho.tpfintech.customerservice.service.CustomerProductService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/customers")
public class CustomerProductController {

    private final CustomerProductService service;

    public CustomerProductController(CustomerProductService service) {
        this.service = service;
    }

    @GetMapping("/{customerId}/products")
    public List<ProductResponseDTO> findProducts(
            @PathVariable("customerId") Long customerId) {

        return service.findByCustomerId(customerId);
    }
}

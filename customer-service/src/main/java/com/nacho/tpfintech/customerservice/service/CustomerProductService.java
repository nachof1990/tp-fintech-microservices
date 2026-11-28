package com.nacho.tpfintech.customerservice.service;

import com.nacho.tpfintech.customerservice.client.ProductClient;
import com.nacho.tpfintech.customerservice.dto.ProductResponseDTO;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerProductService {

    private final ProductClient productClient;

    public CustomerProductService(ProductClient productClient) {
        this.productClient = productClient;
    }

    public List<ProductResponseDTO> findByCustomerId(Long customerId) {
        return productClient.findByCustomerId(customerId);
    }
}

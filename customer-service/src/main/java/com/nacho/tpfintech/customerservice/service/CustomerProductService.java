package com.nacho.tpfintech.customerservice.service;

import com.nacho.tpfintech.customerservice.client.ProductClient;
import com.nacho.tpfintech.customerservice.dto.ProductResponseDTO;
import com.nacho.tpfintech.customerservice.exception.ProductServiceException;
import feign.FeignException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerProductService {

    private final ProductClient productClient;
    private final CustomerService customerService;

    public CustomerProductService(
            ProductClient productClient,
            CustomerService customerService) {

        this.productClient = productClient;
        this.customerService = customerService;
    }

    public List<ProductResponseDTO> findByCustomerId(Long customerId) {
        customerService.findById(customerId);

        try {
            return productClient.findByCustomerId(customerId);
        } catch (FeignException exception) {
            throw new ProductServiceException(customerId, exception);
        }
    }
}

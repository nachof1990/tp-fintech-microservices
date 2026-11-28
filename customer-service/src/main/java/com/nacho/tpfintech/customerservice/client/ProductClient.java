package com.nacho.tpfintech.customerservice.client;

import com.nacho.tpfintech.customerservice.dto.ProductResponseDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "product-service")
public interface ProductClient {

    @GetMapping("/products/customer/{customerId}")
    List<ProductResponseDTO> findByCustomerId(
            @PathVariable("customerId") Long customerId);
}

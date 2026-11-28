package com.nacho.tpfintech.productservice.controller;

import com.nacho.tpfintech.productservice.dto.ProductRequestDTO;
import com.nacho.tpfintech.productservice.dto.ProductResponseDTO;
import com.nacho.tpfintech.productservice.service.ProductService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<ProductResponseDTO> create(
            @RequestBody ProductRequestDTO request) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(service.create(request));
    }

    @GetMapping("/customer/{customerId}")
    public ResponseEntity<List<ProductResponseDTO>> findByCustomerId(
            @PathVariable("customerId") Long customerId) {

        return ResponseEntity.ok(service.findByCustomerId(customerId));
    }
}

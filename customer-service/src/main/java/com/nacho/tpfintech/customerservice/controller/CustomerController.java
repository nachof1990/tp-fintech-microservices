package com.nacho.tpfintech.customerservice.controller;

import com.nacho.tpfintech.customerservice.dto.CustomerRequestDTO;
import com.nacho.tpfintech.customerservice.dto.CustomerResponseDTO;
import com.nacho.tpfintech.customerservice.service.CustomerService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/customers")
public class CustomerController {

    private final CustomerService service;

    public CustomerController(CustomerService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<CustomerResponseDTO> create(
            @RequestBody CustomerRequestDTO request) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(service.create(request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<CustomerResponseDTO> findById(
            @PathVariable("id") Long id) {

        return ResponseEntity.ok(service.findById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CustomerResponseDTO> update(
            @PathVariable("id") Long id,
            @RequestBody CustomerRequestDTO request) {

        return ResponseEntity.ok(service.update(id, request));
    }
}
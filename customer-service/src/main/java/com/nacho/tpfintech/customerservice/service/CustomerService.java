package com.nacho.tpfintech.customerservice.service;

import com.nacho.tpfintech.customerservice.dto.CustomerRequestDTO;
import com.nacho.tpfintech.customerservice.dto.CustomerResponseDTO;
import com.nacho.tpfintech.customerservice.entity.Customer;
import com.nacho.tpfintech.customerservice.exception.CustomerNotFoundException;
import com.nacho.tpfintech.customerservice.mapper.CustomerMapper;
import com.nacho.tpfintech.customerservice.repository.CustomerRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CustomerService {

    private final CustomerRepository repository;
    private final CustomerMapper mapper;

    public CustomerService(CustomerRepository repository, CustomerMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Transactional
    public CustomerResponseDTO create(CustomerRequestDTO request) {
        Customer customer = mapper.toEntity(request);
        return mapper.toResponse(repository.save(customer));
    }

    @Transactional(readOnly = true)
    public CustomerResponseDTO findById(Long id) {
        return mapper.toResponse(findCustomer(id));
    }

    @Transactional
    public CustomerResponseDTO update(Long id, CustomerRequestDTO request) {
        Customer customer = findCustomer(id);
        mapper.updateEntity(request, customer);
        return mapper.toResponse(repository.save(customer));
    }

    private Customer findCustomer(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new CustomerNotFoundException(id));
    }
}

package com.nacho.tpfintech.customerservice.mapper;

import com.nacho.tpfintech.customerservice.dto.CustomerRequestDTO;
import com.nacho.tpfintech.customerservice.dto.CustomerResponseDTO;
import com.nacho.tpfintech.customerservice.entity.Customer;
import org.springframework.stereotype.Component;

@Component
public class CustomerMapper {

    public Customer toEntity(CustomerRequestDTO dto) {
        Customer customer = new Customer();
        updateEntity(dto, customer);
        return customer;
    }

    public void updateEntity(CustomerRequestDTO dto, Customer customer) {
        customer.setName(dto.name());
        customer.setDocument(dto.document());
        customer.setEmail(dto.email());
        customer.setBalance(dto.balance());
    }

    public CustomerResponseDTO toResponse(Customer customer) {
        return new CustomerResponseDTO(
                customer.getId(),
                customer.getName(),
                customer.getDocument(),
                customer.getEmail(),
                customer.getBalance()
        );
    }
}

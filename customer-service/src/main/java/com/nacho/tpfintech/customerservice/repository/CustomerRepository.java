package com.nacho.tpfintech.customerservice.repository;

import com.nacho.tpfintech.customerservice.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
}

package com.nacho.tpfintech.productservice.repository;

import com.nacho.tpfintech.productservice.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {

    List<Product> findByCustomerId(Long customerId);
}

package com.inventory.restockiq.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.inventory.restockiq.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {

}

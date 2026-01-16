package com.inventory.restockiq.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.inventory.restockiq.entity.Product;
import com.inventory.restockiq.repository.ProductRepository;

@Service
public class ProductService {
	@Autowired
	private ProductRepository productRepository;
	
	public Product saveProduct(Product product) {
		return productRepository.save(product);
		
	}
	
	public Product getProductById(long id) {
		return productRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Product NOt Found with id : " + id));
	}
}

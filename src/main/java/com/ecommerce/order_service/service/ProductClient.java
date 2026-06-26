package com.ecommerce.order_service.service;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.ecommerce.order_service.entity.ProductDTO;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;

@FeignClient(
        name = "product-service",
        url = "http://localhost:8082")
public interface ProductClient {
	
	@GetMapping("/products/{id}")
    ProductDTO getProductById(
            @PathVariable Long id);
	
	

}

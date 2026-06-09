package com.ecommerce.order_service.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ecommerce.order_service.dto.OrderRequest;
import com.ecommerce.order_service.entity.Order;
import com.ecommerce.order_service.entity.ProductDTO;
import com.ecommerce.order_service.service.OrderService;
import com.ecommerce.order_service.service.ProductClient;

@RestController
@RequestMapping("/orders")
public class OrderController {

	@Autowired
	private ProductClient productClient;

	@Autowired
	private OrderService orderService;

	@GetMapping("/test/{id}")
	public ProductDTO testFeign(@PathVariable Long id) {

		return productClient.getProductById(id);
	}

	@PostMapping("/place")
	public ResponseEntity<Order> placeOrder(@RequestBody OrderRequest request) {

		Order order = orderService.placeOrder(request);

		return ResponseEntity.ok(order);
	}
}

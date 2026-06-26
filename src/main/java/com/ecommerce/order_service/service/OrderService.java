package com.ecommerce.order_service.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ecommerce.order_service.dto.OrderEvent;
import com.ecommerce.order_service.dto.OrderRequest;
import com.ecommerce.order_service.entity.Order;
import com.ecommerce.order_service.entity.ProductDTO;
import com.ecommerce.order_service.kafka.OrderProducer;
import com.ecommerce.order_service.repository.OrderRepository;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;

@Service
public class OrderService {

    @Autowired
    private ProductClient productClient;
   
    
    private final OrderRepository orderRepository;
    private final OrderProducer producer;

    public OrderService(OrderRepository repository,
                        OrderProducer producer) {
        this.orderRepository = repository;
        this.producer = producer;
    }
    @CircuitBreaker(
            name = "productService",
            fallbackMethod = "getProductFallback")
    public ProductDTO getProduct(Long id) {

        return productClient.getProductById(id);
    }

    
    @CircuitBreaker(
            name = "productService",
            fallbackMethod = "placeOrderFallback")
    public Order placeOrder(
            OrderRequest request) {

        ProductDTO product =
                productClient.getProductById(
                        request.getProductId());

        Order order = new Order();

        order.setProductId(
                product.getId());

        order.setProductName(
                product.getName());

        order.setProductPrice(
                product.getPrice());

        order.setQuantity(
                request.getQuantity());

        order.setTotalPrice(
                product.getPrice()
                * request.getQuantity());
        Order savedOrder = orderRepository.save(order);

        OrderEvent event = new OrderEvent(
                savedOrder.getId(),
                request.getEmail(),
                savedOrder.getProductName());

        producer.sendOrderEvent(event);

        return savedOrder;
    }
    public ProductDTO getProductFallback(Long id, Exception ex) {

        System.out.println("Fallback Executed: "
                + ex.getMessage());

        ProductDTO dto = new ProductDTO();
        dto.setId(id);
        dto.setName("Product Service Down");

        return dto;
    }
    public Order placeOrderFallback(
            OrderRequest request,
            Exception ex) {

        System.out.println("Fallback executed: "
                + ex.getMessage());

        Order order = new Order();
        order.setProductName("Product Service Down");

        return order;
    }
}
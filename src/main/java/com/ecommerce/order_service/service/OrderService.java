package com.ecommerce.order_service.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ecommerce.order_service.dto.OrderRequest;
import com.ecommerce.order_service.entity.Order;
import com.ecommerce.order_service.entity.ProductDTO;
import com.ecommerce.order_service.repository.OrderRepository;

@Service
public class OrderService {

    @Autowired
    private ProductClient productClient;

    @Autowired
    private OrderRepository orderRepository;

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

        return orderRepository.save(order);
    }
}
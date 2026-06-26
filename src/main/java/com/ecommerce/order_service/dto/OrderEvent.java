package com.ecommerce.order_service.dto;

public class OrderEvent {

    private Long orderId;
    private String email;
    private String productName;

    public OrderEvent() {
    }

    public OrderEvent(Long orderId,
                      String email,
                      String productName) {
        this.orderId = orderId;
        this.email = email;
        this.productName = productName;
    }

    public Long getOrderId() {
        return orderId;
    }

    public void setOrderId(Long orderId) {
        this.orderId = orderId;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }
}
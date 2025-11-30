package com.example.betest.dto;

import jakarta.validation.constraints.NotNull;

public class OrderRequest {
    @NotNull(message = "Item ID is Mandatory")
    private Long item;
    @NotNull(message = "Quantity is Mandatory")
    private Long quantity;

    public OrderRequest() {
    }

    public OrderRequest(Long item, Long quantity) {
        this.item = item;
        this.quantity = quantity;
    }

    public Long getItem() {
        return item;
    }

    public void setItem(Long item) {
        this.item = item;
    }

    public Long getQuantity() {
        return quantity;
    }

    public void setQuantity(Long quantity) {
        this.quantity = quantity;
    }
}

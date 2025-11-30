package com.example.betest.dto;

import jakarta.validation.constraints.NotNull;
import org.springframework.web.bind.annotation.PathVariable;

public class InventoryRequest {
    @NotNull(message = "Item ID is Mandatory")
    private Long item;
    @NotNull(message = "Quantity is Mandatory")
    private Long quantity;
    @NotNull(message = "Type is Mandatory")
    private char type;

    public InventoryRequest() {    }

    public InventoryRequest(Long item, Long quantity, char type) {
        this.item = item;
        this.quantity = quantity;
        this.type = type;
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

    public char getType() {
        return type;
    }

    public void setType(char type) {
        this.type = type;
    }
}

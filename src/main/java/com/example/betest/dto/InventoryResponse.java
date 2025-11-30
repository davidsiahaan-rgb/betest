package com.example.betest.dto;

public class InventoryResponse {
    private Long id;
    private Long itemId;
    private Long quantity;
    private char type;

    public InventoryResponse() {    }

    public InventoryResponse(Long id, Long itemId, Long quantity, char type) {
        this.id = id;
        this.itemId = itemId;
        this.quantity = quantity;
        this.type = type;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getItemId() {
        return itemId;
    }

    public void setItemId(Long itemId) {
        this.itemId = itemId;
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

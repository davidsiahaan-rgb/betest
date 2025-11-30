package com.example.betest.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class ItemRequest {
    @NotBlank(message = "Name is Mandatory")
    private String name;
    @NotNull(message = "Price is Mandatory")
    private Long price;

    public ItemRequest() {    }

    public ItemRequest(String name, Long price) {
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Long getPrice() {
        return price;
    }

    public void setPrice(Long price) {
        this.price = price;
    }
}

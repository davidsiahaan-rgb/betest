package com.example.betest.entity;

import jakarta.persistence.*;

import java.util.List;

@Entity
public class Item {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private Long price;
    private Long stock;
    @OneToMany(mappedBy = "item", cascade = CascadeType.REMOVE)
    private List<Order> orders;
    @OneToMany(mappedBy = "item", cascade = CascadeType.REMOVE)
    private List<Inventory> inventories;

    public Item() {    }

    public Item( String name, Long price) {
        this.name = name;
        this.price = price;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public Long getStock() {
        return stock;
    }

    public void setStock(Long stock) {
        this.stock = stock;
    }

    public List<Order> getOrders() {
        return orders;
    }

    public List<Inventory> getInventories() {
        return inventories;
    }
}

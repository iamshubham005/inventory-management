package com.example.inventory.model;


import jakarta.persistence.*;
import lombok.Data;


@Data
@Entity
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    private String name;
    @Column(unique = true)
    private String sku;
    private String description;
    private Double price;
    private Integer quantity;


    @ManyToOne
    @JoinColumn(name = "supplier_id")
    private Supplier supplier;
}
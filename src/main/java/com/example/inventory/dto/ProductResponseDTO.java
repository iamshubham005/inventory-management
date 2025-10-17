package com.example.inventory.dto;


import lombok.Data;


@Data
public class ProductResponseDTO {
    private Long id;
    private String name;
    private String sku;
    private String description;
    private Double price;
    private Integer quantity;
    private String supplierName;
}
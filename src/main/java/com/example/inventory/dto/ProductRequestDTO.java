package com.example.inventory.dto;


import jakarta.validation.constraints.*;
import lombok.Data;


@Data
public class ProductRequestDTO {
    @NotBlank private String name;
    @NotBlank private String sku;
    private String description;
    @NotNull private Double price;
    @NotNull private Integer quantity;
    @NotNull private Long supplierId;
}
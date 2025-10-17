package com.example.inventory.dto;


import jakarta.validation.constraints.NotBlank;
import lombok.Data;


@Data
public class WarehouseDTO {
    @NotBlank private String name;
    private String location;
}
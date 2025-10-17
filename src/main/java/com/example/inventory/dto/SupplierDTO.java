package com.example.inventory.dto;


import jakarta.validation.constraints.*;
import lombok.Data;


@Data
public class SupplierDTO {
    @NotBlank private String name;
    @Email private String contactEmail;
    private String phone;
}
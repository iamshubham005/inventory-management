package com.example.inventory.dto;


import jakarta.validation.constraints.*;
import lombok.Data;


@Data
public class StockMovementRequestDTO {
    @NotNull private Long productId;
    @NotNull private Long warehouseId;
    @NotBlank private String movementType; // INWARD or OUTWARD
    @NotNull private Integer quantity;
}
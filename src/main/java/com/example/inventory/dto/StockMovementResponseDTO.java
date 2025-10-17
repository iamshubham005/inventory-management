package com.example.inventory.dto;


import lombok.Data;
import java.time.LocalDateTime;


@Data
public class StockMovementResponseDTO {
    private Long id;
    private String productName;
    private String warehouseName;
    private String movementType;
    private Integer quantity;
    private LocalDateTime date;
}
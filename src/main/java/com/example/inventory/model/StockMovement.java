package com.example.inventory.model;


import com.example.inventory.enums.MovementType;
import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;


@Data
@Entity
public class StockMovement {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @ManyToOne
    @JoinColumn(name = "product_id")
    private Product product;


    @ManyToOne
    @JoinColumn(name = "warehouse_id")
    private Warehouse warehouse;


    @Enumerated(EnumType.STRING)
    private MovementType movementType;


    private Integer quantity;
    private LocalDateTime date;
}
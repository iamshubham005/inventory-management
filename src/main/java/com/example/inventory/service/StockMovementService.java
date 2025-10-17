package com.example.inventory.service;


import com.example.inventory.dto.StockMovementRequestDTO;
import com.example.inventory.dto.StockMovementResponseDTO;
import java.util.List;


public interface StockMovementService {
    StockMovementResponseDTO recordMovement(StockMovementRequestDTO dto);
    List<StockMovementResponseDTO> getAllMovements();
}
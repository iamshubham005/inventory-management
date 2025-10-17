package com.example.inventory.controller;

import com.example.inventory.dto.StockMovementRequestDTO;
import com.example.inventory.dto.StockMovementResponseDTO;
import com.example.inventory.service.StockMovementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/movements")
public class StockMovementController {

    @Autowired
    private StockMovementService stockMovementService;

    @PostMapping("/record")
    public ResponseEntity<StockMovementResponseDTO> recordMovement(@Valid @RequestBody StockMovementRequestDTO dto) {
        return ResponseEntity.ok(stockMovementService.recordMovement(dto));
    }

    @GetMapping("/all")
    public ResponseEntity<List<StockMovementResponseDTO>> getAllMovements() {
        return ResponseEntity.ok(stockMovementService.getAllMovements());
    }
}

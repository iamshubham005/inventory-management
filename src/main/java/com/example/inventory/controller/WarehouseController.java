package com.example.inventory.controller;

import com.example.inventory.dto.WarehouseDTO;
import com.example.inventory.model.Warehouse;
import com.example.inventory.service.WarehouseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/warehouses")
public class WarehouseController {

    @Autowired
    private WarehouseService warehouseService;

    @PostMapping("/add-warehouse")
    public ResponseEntity<Warehouse> addWarehouse(@Valid @RequestBody WarehouseDTO dto) {
        return ResponseEntity.ok(warehouseService.addWarehouse(dto));
    }

    @GetMapping("/all-warehouses")
    public ResponseEntity<List<Warehouse>> getAllWarehouses() {
        return ResponseEntity.ok(warehouseService.getAllWarehouses());
    }

    @GetMapping("/warehouse/{warehouseId}")
    public ResponseEntity<Warehouse> getWarehouse(@PathVariable Long warehouseId) {
        return ResponseEntity.ok(warehouseService.getWarehouseById(warehouseId));
    }
}

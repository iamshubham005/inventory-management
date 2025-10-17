package com.example.inventory.service;


import com.example.inventory.dto.WarehouseDTO;
import com.example.inventory.model.Warehouse;
import java.util.List;


public interface WarehouseService {
    Warehouse addWarehouse(WarehouseDTO dto);
    List<Warehouse> getAllWarehouses();
    Warehouse getWarehouseById(Long id);
}
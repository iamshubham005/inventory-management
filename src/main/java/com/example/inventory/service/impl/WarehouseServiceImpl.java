package com.example.inventory.service.impl;


import com.example.inventory.dto.WarehouseDTO;
import com.example.inventory.model.Warehouse;
import com.example.inventory.repository.WarehouseRepository;
import com.example.inventory.service.WarehouseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;


@Service
public class WarehouseServiceImpl implements WarehouseService {


    @Autowired private WarehouseRepository warehouseRepository;


    @Override
    public Warehouse addWarehouse(WarehouseDTO dto) {
        Warehouse warehouse = new Warehouse();
        warehouse.setName(dto.getName());
        warehouse.setLocation(dto.getLocation());
        return warehouseRepository.save(warehouse);
    }


    @Override
    public List<Warehouse> getAllWarehouses() {
        return warehouseRepository.findAll();
    }


    @Override
    public Warehouse getWarehouseById(Long id) {
        return warehouseRepository.findById(id).orElseThrow();
    }
}
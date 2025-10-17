package com.example.inventory.service.impl;
import com.example.inventory.enums.MovementType;


import com.example.inventory.dto.StockMovementRequestDTO;
import com.example.inventory.dto.StockMovementResponseDTO;
import com.example.inventory.model.Product;
import com.example.inventory.model.StockMovement;
import com.example.inventory.model.Warehouse;
import com.example.inventory.repository.ProductRepository;
import com.example.inventory.repository.StockMovementRepository;
import com.example.inventory.repository.WarehouseRepository;
import com.example.inventory.service.StockMovementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;


@Service
public class StockMovementServiceImpl implements StockMovementService {


    @Autowired private StockMovementRepository stockMovementRepository;
    @Autowired private ProductRepository productRepository;
    @Autowired private WarehouseRepository warehouseRepository;


    @Override
    public StockMovementResponseDTO recordMovement(StockMovementRequestDTO dto) {
        Product product = productRepository.findById(dto.getProductId()).orElseThrow();
        Warehouse warehouse = warehouseRepository.findById(dto.getWarehouseId()).orElseThrow();


        StockMovement movement = new StockMovement();
        movement.setProduct(product);
        movement.setWarehouse(warehouse);
        movement.setMovementType(MovementType.valueOf(dto.getMovementType()));
        movement.setQuantity(dto.getQuantity());
        movement.setDate(LocalDateTime.now());


        movement = stockMovementRepository.save(movement);


        StockMovementResponseDTO response = new StockMovementResponseDTO();
        response.setId(movement.getId());
        response.setProductName(product.getName());
        response.setWarehouseName(warehouse.getName());
        response.setMovementType(movement.getMovementType().name());
        response.setQuantity(movement.getQuantity());
        response.setDate(movement.getDate());
        return response;
    }


    @Override
    public List<StockMovementResponseDTO> getAllMovements() {
        return stockMovementRepository.findAll().stream().map(movement -> {
            StockMovementResponseDTO dto = new StockMovementResponseDTO();
            dto.setId(movement.getId());
            dto.setProductName(movement.getProduct().getName());
            dto.setWarehouseName(movement.getWarehouse().getName());
            dto.setMovementType(movement.getMovementType().name());
            dto.setQuantity(movement.getQuantity());
            dto.setDate(movement.getDate());
            return dto;
        }).collect(Collectors.toList());
    }
}
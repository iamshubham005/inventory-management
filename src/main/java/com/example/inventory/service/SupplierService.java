package com.example.inventory.service;


import com.example.inventory.dto.SupplierDTO;
import com.example.inventory.model.Supplier;
import java.util.List;


public interface SupplierService {
    Supplier addSupplier(SupplierDTO dto);
    List<Supplier> getAllSuppliers();
    Supplier getSupplierById(Long id);
    Supplier updateSupplier(Long id, SupplierDTO dto);
    void deleteSupplier(Long id);
}
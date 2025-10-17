package com.example.inventory.service.impl;


import com.example.inventory.dto.SupplierDTO;
import com.example.inventory.model.Supplier;
import com.example.inventory.repository.SupplierRepository;
import com.example.inventory.service.SupplierService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;


@Service
public class SupplierServiceImpl implements SupplierService {


    @Autowired private SupplierRepository supplierRepository;


    @Override
    public Supplier addSupplier(SupplierDTO dto) {
        Supplier supplier = new Supplier();
        supplier.setName(dto.getName());
        supplier.setContactEmail(dto.getContactEmail());
        supplier.setPhone(dto.getPhone());
        return supplierRepository.save(supplier);
    }


    @Override
    public List<Supplier> getAllSuppliers() {
        return supplierRepository.findAll();
    }


    @Override
    public Supplier getSupplierById(Long id) {
        return supplierRepository.findById(id).orElseThrow();
    }


    @Override
    public Supplier updateSupplier(Long id, SupplierDTO dto) {
        Supplier supplier = supplierRepository.findById(id).orElseThrow();
        supplier.setName(dto.getName());
        supplier.setContactEmail(dto.getContactEmail());
        supplier.setPhone(dto.getPhone());
        return supplierRepository.save(supplier);
    }


    @Override
    public void deleteSupplier(Long id) {
        supplierRepository.deleteById(id);
    }
}
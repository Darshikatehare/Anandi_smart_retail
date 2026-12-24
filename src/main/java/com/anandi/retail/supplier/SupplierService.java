package com.anandi.retail.supplier;

import java.util.List;
import java.util.Optional;  


import org.springframework.stereotype.Service;

@Service
public class SupplierService {

    private final SupplierRepository supplierRepository;

    public SupplierService(SupplierRepository supplierRepository) {
        this.supplierRepository = supplierRepository;
    }
        public List<Supplier> getAllSuppliers() {
            return supplierRepository.findAll();
        }

        public Supplier getSupplierById(Long id) {
            return supplierRepository.findById(id)
                    .orElseThrow(() -> new ResourceNotFoundException("Supplier not found: " + id));
        }

        public void deleteSupplier(Long id) {
            supplierRepository.deleteById(id);
        }
        
        public Supplier saveSupplier(Supplier supplier) {
            return supplierRepository.save(supplier);
        }
    
}
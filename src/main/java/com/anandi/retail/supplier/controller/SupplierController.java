package com.anandi.retail.supplier.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.anandi.retail.supplier.ResourceNotFoundException;
import com.anandi.retail.supplier.Supplier;
import com.anandi.retail.supplier.SupplierService;
import com.anandi.retail.supplier.dto.SupplierRequestDTO;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/suppliers")
public class SupplierController {
	
	private final SupplierService supplierService;
	
	public SupplierController(SupplierService supplierService){
		this.supplierService= supplierService;
	}
	
	@GetMapping
	public List<Supplier> getAllSuppliers(){
		return supplierService.getAllSuppliers();
	}
	
	@GetMapping("/{id}")
	public Supplier getSupplierById(@PathVariable Long id) {
		
	    return supplierService.getSupplierById(id)
	            .orElseThrow(() -> new ResourceNotFoundException("Supplier not found with ID: "+id));
	}
	
	@PostMapping
	public Supplier createSupplier(@Valid @RequestBody SupplierRequestDTO supplierRequest) {

	    Supplier supplier = new Supplier();
	    supplier.setName(supplierRequest.getName());

	    return supplierService.saveSupplier(supplier);
	}
	
	
	
	@DeleteMapping("/{id}")
	public String deleteSupplier(@PathVariable Long id) {
	    supplierService.deleteSupplier(id);
	    return "Supplier deleted successfully";
	}

}

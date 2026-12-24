package com.anandi.retail.payment;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface SupplierPaymentRepository extends JpaRepository<SupplierPayment, Long> {
      
	
	List<SupplierPayment> findBySupplierIdOrderByPaymentDateAsc(Long supplierId);
}

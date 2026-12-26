package com.anandi.retail.bill;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface PurchaseBillRepository extends JpaRepository<PurchaseBill, Long>{

	
	  // saare bills: PurchaseBillService ke liye
    List<PurchaseBill> findBySupplierIdOrderByBillDateAsc(Long supplierId);
    
	List<PurchaseBill> findBySupplierIdAndStatusOrderByBillDateAsc(Long supplierId, BillStatus status);
}

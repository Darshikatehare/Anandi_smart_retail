package com.anandi.retail.bill;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface PurchaseBillRepository extends JpaRepository<PurchaseBill, Long>{

	
	List<PurchaseBill> findBySupplierIdAndStatusOrderByBillDateAsc(Long supplierId);
}

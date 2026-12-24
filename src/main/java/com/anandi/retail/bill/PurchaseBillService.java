package com.anandi.retail.bill;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.stereotype.Service;

import com.anandi.retail.supplier.Supplier;
import com.anandi.retail.supplier.SupplierService;

@Service
public class PurchaseBillService {
	
	 private final PurchaseBillRepository billRepository;
	    private final SupplierService supplierService;
	    
	    public PurchaseBillService(PurchaseBillRepository billRepository,
                SupplierService supplierService) {
this.billRepository = billRepository;
this.supplierService = supplierService;
}
	    

	    public PurchaseBill addBill(Long supplierId, PurchaseBill bill) {
	        Supplier supplier = supplierService.getSupplierById(supplierId);
	        bill.setId(null);
	        bill.setSupplier(supplier);
	        bill.setPaidAmount(BigDecimal.ZERO);
	        bill.setStatus(BillStatus.PENDING);
	        return billRepository.save(bill);
	    }
	    
	    public List<PurchaseBill> getBills(Long supplierId) {
	        supplierService.getSupplierById(supplierId); // galat ID par 404
	        return billRepository.findBySupplierIdAndStatusOrderByBillDateAsc(supplierId);
	    }

}

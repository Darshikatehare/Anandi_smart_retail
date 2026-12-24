package com.anandi.retail.payment;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.stereotype.Service;

import com.anandi.retail.bill.BillStatus;
import com.anandi.retail.bill.PurchaseBill;
import com.anandi.retail.bill.PurchaseBillRepository;
import com.anandi.retail.supplier.SupplierService;

import jakarta.transaction.Transactional;

@Service
public class SupplierPaymentService {

    private final SupplierPaymentRepository paymentRepository;
    private final PurchaseBillRepository billRepository;
    private final SupplierService supplierService;

    public SupplierPaymentService(SupplierPaymentRepository paymentRepository,
            PurchaseBillRepository billRepository, SupplierService supplierService) {
        this.paymentRepository = paymentRepository;
        this.billRepository = billRepository;
        this.supplierService = supplierService;
    }

    @Transactional
    public SupplierPayment addPayment(Long supplierId, SupplierPayment payment) {
        payment.setId(null);
        payment.setSupplier(supplierService.getSupplierById(supplierId));

        BigDecimal remaining = payment.getAmount();

        for (PurchaseBill bill : billRepository
                .findBySupplierIdAndStatusOrderByBillDateAsc(supplierId, BillStatus.PENDING)) {

            BigDecimal due = bill.getAmount().subtract(bill.getPaidAmount());
            BigDecimal used = remaining.min(due);

            bill.setPaidAmount(bill.getPaidAmount().add(used));
            if (used.compareTo(due) == 0) {
                bill.setStatus(BillStatus.NIL);
            }
            remaining = remaining.subtract(used);

            if (remaining.signum() == 0) break;
        }

        if (remaining.signum() > 0) {
            throw new IllegalArgumentException("Payment is more than the pending amount");
        }
        return paymentRepository.save(payment);
    }

    public List<SupplierPayment> getPayments(Long supplierId) {
        supplierService.getSupplierById(supplierId);
        return paymentRepository.findBySupplierIdOrderByPaymentDateAsc(supplierId);
    }
}
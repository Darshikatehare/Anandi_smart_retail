package com.anandi.retail.payment;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.anandi.retail.payment.dto.SupplierPaymentRequestDTO;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/suppliers/{supplierId}/payments")
public class SupplierPaymentController {

    private final SupplierPaymentService paymentService;

    public SupplierPaymentController(SupplierPaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @PostMapping
    public SupplierPayment addPayment(@PathVariable Long supplierId,
            @Valid @RequestBody SupplierPaymentRequestDTO request) {
        SupplierPayment payment = new SupplierPayment();
        payment.setPaymentDate(request.getPaymentDate());
        payment.setAmount(request.getAmount());
        payment.setReceiptNumber(request.getReceiptNumber());
        payment.setPaymentMode(request.getPaymentMode());
        return paymentService.addPayment(supplierId, payment);
    }

    @GetMapping
    public List<SupplierPayment> getPayments(@PathVariable Long supplierId) {
        return paymentService.getPayments(supplierId);
    }
}
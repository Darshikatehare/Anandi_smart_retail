package com.anandi.retail.bill.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.anandi.retail.bill.PurchaseBill;
import com.anandi.retail.bill.PurchaseBillService;
import com.anandi.retail.bill.dto.PurchaseBillRequestDTO;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/suppliers/{supplierId}/bills")
public class PurchaseBillController {

    private final PurchaseBillService billService;

    public PurchaseBillController(PurchaseBillService billService) {
        this.billService = billService;
    }

    @PostMapping
    public PurchaseBill addBill(@PathVariable Long supplierId,
                                @Valid @RequestBody PurchaseBillRequestDTO request) {
        PurchaseBill bill = new PurchaseBill();
        bill.setBillNumber(request.getBillNumber());
        bill.setBillDate(request.getBillDate());
        bill.setAmount(request.getAmount());
        return billService.addBill(supplierId, bill);
    }

    @GetMapping
    public List<PurchaseBill> getBills(@PathVariable Long supplierId) {
        return billService.getBills(supplierId);
    }
}
package com.anandi.retail.bill.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class PurchaseBillRequestDTO {
	
	  @NotBlank(message = "Bill number is required")
	    private String billNumber;

	    public String getBillNumber() {
		return billNumber;
	}

	public void setBillNumber(String billNumber) {
		this.billNumber = billNumber;
	}

	public LocalDate getBillDate() {
		return billDate;
	}

	public void setBillDate(LocalDate billDate) {
		this.billDate = billDate;
	}

	public BigDecimal getAmount() {
		return amount;
	}

	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}

		@NotNull(message = "Bill date is required")
	    private LocalDate billDate;

	    @NotNull(message = "Amount is required")
	    @Positive(message = "Amount must be greater than 0")
	    private BigDecimal amount;
	}


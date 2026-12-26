package com.anandi.retail.payment.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.anandi.retail.payment.PaymentMode;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class SupplierPaymentRequestDTO {

	

	    @NotNull(message = "Payment date is required")
	    private LocalDate paymentDate;

	    public LocalDate getPaymentDate() {
			return paymentDate;
		}

		public void setPaymentDate(LocalDate paymentDate) {
			this.paymentDate = paymentDate;
		}

		public BigDecimal getAmount() {
			return amount;
		}

		public void setAmount(BigDecimal amount) {
			this.amount = amount;
		}

		public String getReceiptNumber() {
			return receiptNumber;
		}

		public void setReceiptNumber(String receiptNumber) {
			this.receiptNumber = receiptNumber;
		}

		public PaymentMode getPaymentMode() {
			return paymentMode;
		}

		public void setPaymentMode(PaymentMode paymentMode) {
			this.paymentMode = paymentMode;
		}

		@NotNull(message = "Amount is required")
	    @Positive(message = "Amount must be greater than 0")
	    private BigDecimal amount;

	    private String receiptNumber;

	    @NotNull(message = "Payment mode is required")
	    private PaymentMode paymentMode;
	}


package com.financetracker.model.loan;

import java.time.LocalDateTime;

public class LoanPayment {

    private final int paymentId;
    private final double interestPayment;
    private final double principalPayment;
    private final LocalDateTime dateOfPayment;

    public LoanPayment(
            int paymentId,
            LocalDateTime dateOfPayment,
            double interestPayment,
            double principalPayment
    ) {
        this.paymentId = paymentId;
        this.dateOfPayment = dateOfPayment;
        this.interestPayment = interestPayment;
        this.principalPayment = principalPayment;
    }

    public int getPaymentId() { return paymentId; }
    public double getInterestPayment() { return interestPayment; }
    public double getPrincipalPayment() { return principalPayment; }
    public LocalDateTime getLoanPaymentDate() { return dateOfPayment; }

    public String toString() {
        return "\nPaymentId: " + paymentId +
                "\nInterestPayment: " + interestPayment +
                "\nPrincipalPayment: " + principalPayment +
                "\nDateOfPayment: " + dateOfPayment + "\n";
    }
}

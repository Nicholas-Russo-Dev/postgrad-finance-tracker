package com.financetracker.interfaces;

public interface Payable {
    long getLoanId();
    void makePayment(double amount);
    double getRemainingBalance();
    double calculateTotalInterest();
    int estimateMonthsRemaining();
    String getLoanTypeName();
}

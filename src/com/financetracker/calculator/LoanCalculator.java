package com.financetracker.calculator;

import com.financetracker.model.loan.LoanPayment;

import java.time.LocalDateTime;
import java.util.ArrayList;

public interface LoanCalculator {
    ArrayList<LoanPayment> calculateAllLoanPayments(double principal, double annualInterestRate, double monthlyPayment, int loanTerm, LocalDateTime startDate);
    double calculateMonthlyPayment(double principal, double annualInterestRate, int loanTerm);
    double calculateTotalInterest(double principal, double annualInterestRate, int loanTerm);
    int estimateMonthsRemaining(double currentBalance, double annualInterestRate, double monthlyPayment);
}

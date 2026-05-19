package com.financetracker.calculator;

import com.financetracker.model.loan.LoanPayment;

import java.time.LocalDateTime;
import java.util.ArrayList;

public class AmortizationCalculator implements LoanCalculator {
    private static AmortizationCalculator instance;

    private AmortizationCalculator() {}

    public static AmortizationCalculator getInstance() {
        if (instance == null) {
            instance = new AmortizationCalculator();
        }
        return instance;
    }


    /**
     * Calculates the monthly payment at each month including the amount of principal and interest.
     *
     * @param principal             the original loan amount
     * @param annualInterestRate    the annual interest rate as a percentage
     * @param monthlyPayment        the fixed monthly payment using the amortization formula
     * @param loanTerm              the loan term in months
     * @return an ArrayList of LoanPayment including the interest and principal breakdown at given month
     */
    @Override
    public ArrayList<LoanPayment> calculateAllLoanPayments(double principal, double annualInterestRate, double monthlyPayment, int loanTerm, LocalDateTime startDate) {
        ArrayList<LoanPayment> loanPayments = new ArrayList<>();
        double monthlyRate = annualInterestRate / 100 / 12;
        double monthlyInterestPayment;
        double principalPayment;
        LocalDateTime currentDate = startDate;

        double balance = principal;

        for (int i = 0; i < loanTerm; i++) {
            monthlyInterestPayment = balance * monthlyRate;
            principalPayment = monthlyPayment - monthlyInterestPayment;
            balance -= principalPayment;
            currentDate = currentDate.plusMonths(1);
            loanPayments.add(new LoanPayment(i + 1, currentDate, monthlyInterestPayment, principalPayment));
        }
        return loanPayments;
    }

    /**
     * Calculates the fixed monthly payment using the amortization formula.
     *
     * @param principal             the original loan amount
     * @param annualInterestRate    the annual interest rate as a percentage
     * @param loanTerm              the loan term in months
     * @return the fixed monthly payment amount
     */
    @Override
    public double calculateMonthlyPayment(double principal, double annualInterestRate, int loanTerm) {
        double monthlyRate = annualInterestRate / 100 / 12;
        return principal * (monthlyRate * Math.pow(1 + monthlyRate, loanTerm)) / (Math.pow(1 + monthlyRate, loanTerm) - 1);
    }

    /**
     * Calculates the total interest paid on the loan.
     *
     * @param principal             the original loan amount
     * @param annualInterestRate    the annual interest rate as a percentage
     * @param loanTerm              the loan term in months
     * @return the total interest payment on the loan
     */
    @Override
    public double calculateTotalInterest(double principal, double annualInterestRate, int loanTerm) {
        double monthlyPayment = calculateMonthlyPayment(principal, annualInterestRate, loanTerm);
        return (monthlyPayment * loanTerm) - principal;
    }

    /**
     * Calculates the months remaining on the loan (Rounds up, month 1.2 = 2 months).
     *
     * @param currentBalance        the balance remaining on the loan
     * @param annualInterestRate    the annual interest rate as a percentage
     * @param monthlyPayment        the fixed monthly payment using the amortization formula
     * @return the months remaining on the loan
     */
    @Override
    public int estimateMonthsRemaining(double currentBalance, double annualInterestRate, double monthlyPayment) {
        double monthlyRate = annualInterestRate / 100 / 12;
        return (int) Math.ceil(-Math.log(1 - (currentBalance * monthlyRate / monthlyPayment)) / Math.log(1 + monthlyRate));
    }
}

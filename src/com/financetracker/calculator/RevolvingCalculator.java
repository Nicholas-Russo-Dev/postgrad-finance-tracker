package com.financetracker.calculator;

import com.financetracker.model.loan.LoanPayment;

import java.time.LocalDateTime;
import java.util.ArrayList;

public class RevolvingCalculator implements LoanCalculator {
    private static RevolvingCalculator instance;

    private RevolvingCalculator() {}

    public static RevolvingCalculator getInstance() {
        if (instance == null) {
            instance = new RevolvingCalculator();
        }
        return instance;
    }


    /**
     * Simulates all monthly payments for a revolving credit balance
     * until the balance reaches zero or loanTerm months have passed.
     * Returns an empty list if the monthly payment is less than the
     * first month's interest charge, meaning the balance shall never be paid off.
     *
     * @param principal             the current outstanding balance
     * @param annualInterestRate    the annual interest rate as a percentage
     * @param monthlyPayment        the fixed amount paid each month
     * @param loanTerm              the maximum number of months to simulate
     * @param startDate             the date of the first payment
     * @return an ArrayList of LoanPayment with the interest and principal breakdown per month
     */
    @Override
    public ArrayList<LoanPayment> calculateAllLoanPayments(double principal, double annualInterestRate, double monthlyPayment, int loanTerm, LocalDateTime startDate) {
        ArrayList<LoanPayment> loanPayments = new ArrayList<>();
        double monthlyRate = annualInterestRate / 100 / 12;
        double interestCharge;
        double principalPayment;
        LocalDateTime currentDate = startDate;
        int months = 0;

        while (principal > 0.01 && months < loanTerm) {
            interestCharge = principal * monthlyRate;
            if (monthlyPayment < interestCharge) return loanPayments;
            principalPayment = monthlyPayment - interestCharge;
            principal -= principalPayment;
            currentDate = currentDate.plusMonths(1);
            loanPayments.add(new LoanPayment(months + 1, currentDate, interestCharge, principalPayment));
            months++;
        }
        return loanPayments;
    }

    /**
     * Calculates the minimum monthly payment for a revolving credit balance.
     * Returns the greater of $25 or 2% of the current balance.
     * annualInterestRate and loanTerm are not used in this calculation.
     *
     * @param principal             the current outstanding balance
     * @param annualInterestRate    not used for revolving minimum payment calculation
     * @param loanTerm              not used for revolving minimum payment calculation
     * @return the minimum monthly payment due
     */
    @Override
    public double calculateMonthlyPayment(double principal, double annualInterestRate, int loanTerm) {
        return Math.max(25, principal * 0.02);
    }

    /**
     * Calculates the total interest paid on a revolving credit balance
     * when making only minimum payments each month.
     * Simulates month by month until the balance reaches zero or
     * 600 months (50 years) as a safety cap.
     * loanTerm is not used in this calculation.
     *
     * @param principal             the current outstanding balance
     * @param annualInterestRate    the annual interest rate as a percentage
     * @param loanTerm              not used, simulation runs until balance reaches zero
     * @return the total interest paid over the life of the balance
     */
    @Override
    public double calculateTotalInterest(double principal, double annualInterestRate, int loanTerm) {
        double monthlyRate = annualInterestRate / 100 / 12;
        double interestCharge;
        double minimumPayment;
        double totalInterest = 0;
        int maxMonths = 600; // 50 years for a reasonable ceiling (safety cap)
        int months = 0;

        while (principal > 0.01 && months < maxMonths) {
            interestCharge = principal * monthlyRate;
            minimumPayment = Math.max(25, principal * 0.02);
            principal = principal + interestCharge - minimumPayment;
            totalInterest += interestCharge;
            months++;
        }
        return totalInterest;
    }

    /**
     * Estimates the number of months remaining to pay off a revolving credit balance.
     * Simulates month by month subtracting the monthly payment from the balance.
     * Returns -1 if the monthly payment is less than the interest charged,
     * meaning the balance shall never be paid off at this payment amount.
     * Uses a 600 month (50 year) safety cap to prevent infinite simulation.
     *
     * @param currentBalance        the current outstanding balance
     * @param annualInterestRate    the annual interest rate as a percentage
     * @param monthlyPayment        the fixed amount paid each month
     * @return the estimated months remaining, or -1 if the balance shall never be paid off
     */
    @Override
    public int estimateMonthsRemaining(double currentBalance, double annualInterestRate, double monthlyPayment) {
        double monthlyRate = annualInterestRate / 100 / 12;
        double interestCharge;
        int maxMonths = 600;
        int months = 0;

        while (currentBalance > 0.01 && months < maxMonths) {
            interestCharge = currentBalance * monthlyRate;
            if (monthlyPayment < interestCharge) return -1;
            currentBalance = currentBalance + interestCharge - monthlyPayment;
            months++;
        }
        return months;
    }
}
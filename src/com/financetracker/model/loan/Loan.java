package com.financetracker.model.loan;

import com.financetracker.calculator.AmortizationCalculator;
import com.financetracker.calculator.LoanCalculator;
import com.financetracker.calculator.RevolvingCalculator;
import com.financetracker.enums.LoanType;
import com.financetracker.interfaces.Payable;

import java.time.LocalDateTime;
import java.util.ArrayList;

public abstract class Loan implements Comparable<Loan>, Payable {

    private final double principalAmount;
    private double currentBalance;
    private final double annualInterestRate;
    private final double minimumMonthlyPayment;
    private final LocalDateTime startDate;
    private final int loanTerm;
    private final String description;
    private final LoanType loanType;
    private final long loanId;
    private final LoanCalculator loanCalculator;

    public Loan(
            double principalAmount,
            double currentBalance,
            double annualInterestRate,
            LocalDateTime startDate,
            int loanTerm,
            String description,
            LoanType loanType,
            long loanId
    ) {
        if (principalAmount <= 0) {
            throw new IllegalArgumentException("principalAmount must be positive");
        }

        if (currentBalance < 0) {
            throw new IllegalArgumentException("currentBalance cannot be negative");
        }

        if (annualInterestRate <= 0) {
            throw new IllegalArgumentException("annualInterestRate must be positive");
        }

        if (startDate == null) {
            throw new IllegalArgumentException("startDate cannot be null");
        }

        if (loanTerm <= 0) {
            throw new IllegalArgumentException("loanTerm must be positive");
        }

        if (description == null) {
            throw new IllegalArgumentException("description cannot be null");
        }

        if (loanType == null) {
            throw new IllegalArgumentException("loanType cannot be null");
        }

        if (loanId < 0) {
            throw new IllegalArgumentException("loanId cannot be negative");
        }

        this.principalAmount = principalAmount;
        this.currentBalance = currentBalance;
        this.annualInterestRate = annualInterestRate;
        this.startDate = startDate;
        this.loanTerm = loanTerm;
        this.description = description;
        this.loanType = loanType;
        this.loanId = loanId;

        this.loanCalculator = switch (loanType.getCalculationType()) {
            case AMORTIZING -> AmortizationCalculator.getInstance();
            case REVOLVING ->  RevolvingCalculator.getInstance();
        };

        this.minimumMonthlyPayment = loanCalculator.calculateMonthlyPayment(principalAmount, annualInterestRate, loanTerm);
    }

    public double getPrincipalAmount() { return principalAmount; }
    public double getAnnualInterestRate() { return annualInterestRate; }
    public double getMinimumMonthlyPayment() { return minimumMonthlyPayment; }
    public LocalDateTime getStartDate() { return startDate; }
    public int getLoanTerm() { return loanTerm; }
    public String getDescription() { return description; }
    public LoanType getLoanType() { return loanType; }
    public long getLoanId() { return loanId; }

    // Ex: LoanType.STUDENT returns "STUDENT"
    public String getLoanTypeName() { return loanType.name(); }

    public double getRemainingBalance() { return currentBalance; }

    public abstract String getSummary();

    @Override
    public void makePayment(double amount) {
        setCurrentBalance(getRemainingBalance() - amount);
    }

    @Override
    public double calculateTotalInterest() {
        return loanCalculator.calculateTotalInterest(principalAmount, annualInterestRate, loanTerm);
    }

    @Override
    public int estimateMonthsRemaining() {
        return loanCalculator.estimateMonthsRemaining(getRemainingBalance(), annualInterestRate, minimumMonthlyPayment);
    }

    /**
     * Setter for currentBalance so that subclasses can update it when a
     * payment is made.
     * Only Loan and its subclasses shall call setCurrentBalance method.
     *
     * @param newBalance after payment is made
     */
    protected void setCurrentBalance(double newBalance) {
        if (newBalance < 0) {
            throw new IllegalArgumentException("newBalance cannot be negative");
        }
        this.currentBalance = newBalance;
    }

    public ArrayList<LoanPayment> getPaymentSchedule() {
        return loanCalculator.calculateAllLoanPayments(
                getPrincipalAmount(),
                getAnnualInterestRate(),
                getMinimumMonthlyPayment(),
                getLoanTerm(),
                getStartDate()
        );
    }

    @Override
    public int compareTo(Loan other) {
        return this.startDate.compareTo(other.startDate);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Loan)) return false;
        Loan other = (Loan) o;
        return this.loanId == other.loanId;
    }

    @Override
    public int hashCode() {
        return Long.hashCode(this.loanId);
    }

    @Override
    public String toString() {
        return "Loan:" +
                "\nType: " + getLoanTypeName() +
                "\nPrincipal Amount: $" + this.principalAmount +
                "\nCurrent Balance: $" + this.currentBalance +
                "\nAnnual Interest Rate: " + this.annualInterestRate + "%" +
                "\nMinimum Monthly Payment: $" + this.minimumMonthlyPayment +
                "\nStart Date: " + this.startDate +
                "\nLoan Term: " + this.loanTerm + " Months" +
                "\nDescription: " + this.description +
                "\nLoan Id: " + this.loanId + "\n";
    }
}

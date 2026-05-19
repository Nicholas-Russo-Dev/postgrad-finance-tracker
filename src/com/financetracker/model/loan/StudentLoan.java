package com.financetracker.model.loan;

import com.financetracker.enums.LoanType;

import java.time.LocalDateTime;

public class StudentLoan extends Loan {

    private final int gracePeriodMonths;
    private final boolean isFederal;

    public StudentLoan(
            double principalAmount,
            double currentBalance,
            double annualInterestRate,
            LocalDateTime startDate,
            int loanTerm,
            String description,
            long loanId,

            int gracePeriodMonths,
            boolean isFederal
    ) {
        super(principalAmount, currentBalance, annualInterestRate, startDate, loanTerm, description, LoanType.STUDENT, loanId);

        if (gracePeriodMonths < 0) {
            throw new IllegalArgumentException("gracePeriodMonths cannot be negative.");
        }

        this.gracePeriodMonths = gracePeriodMonths;
        this.isFederal = isFederal;
    }

    public int getGracePeriodMonths() { return gracePeriodMonths; }
    public boolean isFederal() { return isFederal; }

    @Override
    public String getSummary() {
        return "Student Loan: $" + getRemainingBalance() + " | Grace Period Months: " + gracePeriodMonths + " Federal Loan: " + isFederal;
    }

    @Override
    public String toString() {
        return super.toString() +
                "\nGrace Period Months: " + this.gracePeriodMonths +
                "\nFederal: " + this.isFederal + "\n";
    }
}

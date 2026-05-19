package com.financetracker.model.loan;

import com.financetracker.enums.LoanType;

import java.time.LocalDateTime;

public class CreditCard extends Loan {

    private final double creditLimit;
    private final String cardName;

    public CreditCard(
            double principalAmount,
            double currentBalance,
            double annualInterestRate,
            LocalDateTime startDate,
            int loanTerm,
            String description,
            long loanId,

            double creditLimit,
            String cardName
    ) {
        super(principalAmount, currentBalance, annualInterestRate, startDate, loanTerm, description, LoanType.CREDIT_CARD, loanId);

        if (creditLimit <= 0) {
            throw new IllegalArgumentException("creditLimit must be positive.");
        }

        if (cardName == null || cardName.isBlank()) {
            throw new IllegalArgumentException("cardName cannot be blank.");
        }

        this.creditLimit = creditLimit;
        this.cardName = cardName;
    }

    public double getCreditLimit() { return creditLimit; }
    public String getCardName() { return cardName; }

    @Override
    public String getSummary() {
        return "Credit Card Loan: $" + getRemainingBalance() + " | $" + creditLimit + " " + cardName;
    }

    @Override
    public String toString() {
        return super.toString() +
                "\nCredit Limit: $" +  creditLimit +
                "\nCard Name: " + cardName + "\n";
    }
}

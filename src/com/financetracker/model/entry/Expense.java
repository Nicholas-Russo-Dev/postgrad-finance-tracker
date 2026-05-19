package com.financetracker.model.entry;

import com.financetracker.enums.EntryCategory;
import com.financetracker.enums.PaymentMethod;

import java.time.LocalDateTime;

/**
 * Represents an expense entry in the finance tracker.
 * Extends {@link FinancialEntry} with expense specific fields
 * such as payment method and whether the expense recurs.
 */
public class Expense extends FinancialEntry {

    private final boolean isRecurringExpense;
    private final PaymentMethod paymentMethod;

    /**
     * Constructs a new Expense entry.
     *
     * @param amount                the monetary amount, shall not be negative
     * @param date                  the date of the expense, shall not be null
     * @param description           a brief description, shall not be blank
     * @param entryCategory         the category of this expense, shall not be null
     * @param entryId               a unique identifier for this entry
     * @param isRecurringExpense    true if this expense repeats on a regular basis
     * @param paymentMethod         the method used to pay, shall not be null
     * @throws IllegalArgumentException if payment is null
     */
    public Expense(
            double amount,
            LocalDateTime date,
            String description,
            EntryCategory entryCategory,
            long entryId,
            boolean isRecurringExpense,
            PaymentMethod paymentMethod
    ) {
        super(amount, date, description, entryCategory, entryId);

        if (paymentMethod == null) {
            throw new IllegalArgumentException("PaymentMethod is null");
        }

        this.isRecurringExpense = isRecurringExpense;
        this.paymentMethod = paymentMethod;
    }

    @Override
    public String getEntryType() {
        return "EXPENSE";
    }

    @Override
    public String getSummary() {
        return "EXPENSE | $" + getAmount() + " | " + getEntryCategory() + " | " + paymentMethod + "\n";
    }

    public boolean getIsRecurringExpense() {
        return isRecurringExpense;
    }

    public PaymentMethod getPaymentMethod() {
        return paymentMethod;
    }

    @Override
    public String toString() {
        return super.toString() +
                "Recurring: " + isRecurringExpense + "\n" +
                "Payment Method: " + paymentMethod + "\n";
    }
}

package com.financetracker.model;

import com.financetracker.enums.EntryCategory;
import com.financetracker.enums.PaymentMethod;

import java.time.LocalDateTime;

public class Expense extends FinancialEntry {

    private final boolean isRecurringExpense;
    private final PaymentMethod paymentMethod;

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
            throw new IllegalArgumentException("paymentMethod is null");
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

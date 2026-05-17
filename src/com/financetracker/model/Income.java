package com.financetracker.model;

import com.financetracker.enums.EntryCategory;
import com.financetracker.enums.IncomeSource;

import java.time.LocalDateTime;

public class Income extends FinancialEntry {

    private final boolean isRecurringIncome;
    private final IncomeSource incomeSource;

    public Income(
            double amount,
            LocalDateTime date,
            String description,
            EntryCategory entryCategory,
            long entryId,
            boolean isRecurringIncome,
            IncomeSource incomeSource
    ) {
        super(amount, date, description, entryCategory, entryId);

        if (incomeSource == null) {
            throw new IllegalArgumentException("incomeSource cannot be null.");
        }

        this.isRecurringIncome = isRecurringIncome;
        this.incomeSource = incomeSource;
    }

    public boolean getIsRecurringIncome() {
        return isRecurringIncome;
    }

    public IncomeSource getIncomeSource() {
        return incomeSource;
    }

    @Override
    public String getEntryType() {
        return "INCOME";
    }

    @Override
    public String getSummary() {
        return "INCOME | $" + getAmount() + " | " + incomeSource + "\n";
    }

    @Override
    public String toString() {
        return super.toString() +
                "Recurring: " + isRecurringIncome + "\n" +
                "com.financetracker.model.Income Source: " + incomeSource + "\n";
    }
}

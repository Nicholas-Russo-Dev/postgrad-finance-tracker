package com.financetracker.model.entry;

import com.financetracker.enums.EntryCategory;
import com.financetracker.enums.IncomeSource;

import java.time.LocalDateTime;

/**
 * Represents an income entry in the finance tracker.
 * Extends {@link FinancialEntry} with income specific fields
 * such as source of income and whether the income recurs.
 */
public class Income extends FinancialEntry {

    private final boolean isRecurringIncome;
    private final IncomeSource incomeSource;

    /**
     * Constructs a new Income entry
     *
     * @param amount                the monetary amount, shall not be negative
     * @param date                  the date of the income, shall not be null
     * @param description           a brief description, shall not be blank
     * @param entryCategory         the category of this income, shall not be null
     * @param entryId               a unique identifier for this entry
     * @param isRecurringIncome     true if this income repeats on a regular basis
     * @param incomeSource          the source of income, shall not be null
     * @throws IllegalArgumentException if IncomeSource is null
     */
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
                "Income Source: " + incomeSource + "\n";
    }
}

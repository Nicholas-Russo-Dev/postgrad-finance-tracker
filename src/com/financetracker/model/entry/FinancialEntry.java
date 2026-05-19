package com.financetracker.model.entry;

import com.financetracker.enums.EntryCategory;
import com.financetracker.interfaces.Trackable;

import java.time.LocalDateTime;

/**
 * Abstract base class representing a financial entry in the tracker.
 * All entries are immutable once created and are ordered chronologically
 * by default via the {@link Comparable} implementation.
 *
 * <p>
 *     Subclasses shall define their entry type.
 *     Subclasses shall define their summary format.
 * </p>
 */
public abstract class FinancialEntry implements Comparable<FinancialEntry>, Trackable {

    private final double amount;
    private final LocalDateTime date;
    private final String description;
    private final EntryCategory entryCategory;
    private final long entryId;

    /**
     * Constructs a new FinancialEntry with the given fields.
     *
     * @param amount            the monetary amount, shall not be negative
     * @param date              the date of the entry, must not be null
     * @param description       a brief description, shall not be blank
     * @param entryCategory     the category of this entry, shall not be null
     * @param entryId           a unique identifier for this entry
     * @throws IllegalArgumentException if any validation rule is violated
     */
    public FinancialEntry(
            double amount,
            LocalDateTime date,
            String description,
            EntryCategory entryCategory,
            long entryId
    ) {

        if (amount < 0) {
            throw new IllegalArgumentException("Amount cannot be negative");
        }

        if (date == null) {
            throw new IllegalArgumentException("Date cannot be null");
        }

        if (description == null || description.isBlank()) {
            throw new IllegalArgumentException("Description cannot be blank");
        }

        if (entryCategory == null) {
            throw new IllegalArgumentException("EntryCategory cannot be null");
        }

        this.amount = amount;
        this.date = date;
        this.description = description;
        this.entryCategory = entryCategory;
        this.entryId = entryId;
    }

    public double getAmount() { return amount; }
    public LocalDateTime getDate() { return date; }
    public String getDescription() { return description; }
    public EntryCategory getEntryCategory() { return entryCategory; }
    public long getEntryId() { return entryId; }

    /**
     * Returns the type of this entry as a string ("EXPENSE" or "INCOME").
     * Each subclass shall define its own type of identifier.
     *
     * @return the entry type string
     */
    public abstract String getEntryType();

    /**
     * Returns a concise, one line summary of this entry for display purposes.
     * Each subclass shall define its own format based on its relevant fields.
     *
     * @return a formatted summary string
     */
    public abstract String getSummary();

    /**
     * Compares entries chronologically by date.
     * This defines the natural ordering used by sorting utilities.
     */
    @Override
    public int compareTo(FinancialEntry other) {
        return this.date.compareTo(other.date); // natural order = chronological
    }

    // Two entries are equal if and only if they share the same entryId.
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof FinancialEntry)) return false;
        FinancialEntry other = (FinancialEntry) o;
        return this.entryId == other.entryId;
    }

    @Override
    public int hashCode() {
        return Long.hashCode(this.entryId);
    }

    @Override
    public String toString() {
        return "Financial Entry:" +
                "\nType: " + getEntryType() +
                "\nAmount: $" + this.amount +
                "\nDate: " + this.date +
                "\nDescription: " + this.description +
                "\nCategory: " + this.entryCategory +
                "\nEntry Id: " + this.entryId + "\n";
    }
}

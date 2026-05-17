package com.financetracker.repository;

import com.financetracker.interfaces.Trackable;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Optional;

public class EntryRepository <T extends Trackable> {

    private final ArrayList<T> entryList;

    public EntryRepository() {
        this.entryList = new ArrayList<>();
    }

    public void addEntry(T entry) {
        this.entryList.add(entry);
    }

    public void removeEntryById(long entryId) {
        Iterator<T> iterator = this.entryList.iterator();
        while (iterator.hasNext()) {
            if (iterator.next().getEntryId() == entryId) {
                iterator.remove();
                return;
            }
        }
    }

    public Optional<T> getEntryById(long entryId) {
        for (T entry : this.entryList) {
            if (entry.getEntryId() == entryId) {
                return Optional.of(entry);
            }
        }

        return Optional.empty();
    }

    public ArrayList<T> getAllEntriesByEntryType(String entryType) {
        ArrayList<T> entryListByCategory = new ArrayList<>();
        for (T entry : this.entryList) {
            if (entry.getEntryType().equals(entryType)) {
                entryListByCategory.add(entry);
            }
        }

        return entryListByCategory;
    }

    public double getAmountByEntryType(String entryType) {
        double amount = 0;
        for (T entry : this.entryList) {
            if (entry.getEntryType().equals(entryType)) {
                amount += entry.getAmount();
            }
        }

        return amount;
    }

    public ArrayList<T> getEntryList() {
        return new ArrayList<>(this.entryList);
    }

}

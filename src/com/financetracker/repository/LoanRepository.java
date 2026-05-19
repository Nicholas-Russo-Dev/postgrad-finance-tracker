package com.financetracker.repository;

import com.financetracker.interfaces.Payable;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Optional;

public class LoanRepository <T extends Payable> {

    private final ArrayList<T> loansList;

    public LoanRepository() { this.loansList = new ArrayList<>(); }

    public void addLoan(T loan) { this.loansList.add(loan); }

    public void removeLoanById(long loanId) {
        Iterator<T> iterator = this.loansList.iterator();
        while (iterator.hasNext()) {
            if (iterator.next().getLoanId() == loanId) {
                iterator.remove();
                return;
            }
        }
    }

    public Optional<T> getLoanById(long loanId) {
        for (T loan : this.loansList) {
            if (loan.getLoanId() == loanId) {
                return Optional.of(loan);
            }
        }
        return Optional.empty();
    }

    public ArrayList<T> getAllLoansByLoanType(String loanType) {
        ArrayList<T> loans = new ArrayList<>();
        for (T loan : this.loansList) {
            if (loan.getLoanTypeName().equals(loanType)) {
                loans.add(loan);
            }
        }
        return loans;
    }

    public double getAmountByLoanType(String loanType) {
        double amount = 0;
        for (T loan : this.loansList) {
            if (loan.getLoanTypeName().equals(loanType)) {
                amount += loan.getRemainingBalance();
            }
        }
        return amount;
    }

    public double getTotalRemainingBalance() {
        double total = 0;
        for (T loan : this.loansList) {
            total += loan.getRemainingBalance();
        }
        return total;
    }

    public ArrayList<T> getLoansList() { return new ArrayList<>(this.loansList); }
}

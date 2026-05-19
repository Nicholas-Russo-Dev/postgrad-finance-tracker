package com.financetracker;

import com.financetracker.enums.EntryCategory;
import com.financetracker.enums.IncomeSource;
import com.financetracker.enums.LoanType;
import com.financetracker.enums.PaymentMethod;
import com.financetracker.model.entry.Expense;
import com.financetracker.model.entry.FinancialEntry;
import com.financetracker.model.entry.Income;
import com.financetracker.model.loan.Loan;
import com.financetracker.model.loan.LoanPayment;
import com.financetracker.model.loan.StudentLoan;
import com.financetracker.repository.EntryRepository;
import com.financetracker.repository.LoanRepository;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Optional;

public class Main {
    public static void main(String[] args) {
        System.out.println("Starting Finance Tracker Software");

        EntryRepository<FinancialEntry> entryRepo = new EntryRepository<>();

        FinancialEntry expense = new Expense(
                400.00,
                LocalDateTime.now(),
                "MacBook",
                EntryCategory.ENTERTAINMENT,
                1,
                false,
                PaymentMethod.DEBIT
        );
        System.out.println(expense);
        System.out.println(expense.getSummary());
        entryRepo.addEntry(expense);

        FinancialEntry income = new Income(
                1000,
                LocalDateTime.now(),
                "Weekly Salary from job",
                EntryCategory.SALARY,
                2,
                true,
                IncomeSource.EMPLOYER
        );
        System.out.println(income);
        System.out.println(income.getSummary());
        entryRepo.addEntry(income);

        entryRepo.getEntryList();
        for (FinancialEntry entry : entryRepo.getEntryList()) {
            System.out.println(entry);
        }

        // test getEntryById with valid ID
        Optional<FinancialEntry> found = entryRepo.getEntryById(1);
        found.ifPresent(e -> System.out.println("Found: " + e.getDescription()));

        // Test getEntryById with fake ID
        Optional<FinancialEntry> notFound = entryRepo.getEntryById(100);
        System.out.println("Empty: " + notFound.isEmpty());

        // test removeEntryById
        entryRepo.removeEntryById(1);
        System.out.println("Size after remove: " + entryRepo.getEntryList().size());

        // test validation
        try {
            FinancialEntry bad = new Expense(-100, LocalDateTime.now(), "test", EntryCategory.FOOD, 3, false, PaymentMethod.CASH);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught expected exception: " + e.getMessage());
        }

        Loan studentLoan = new StudentLoan(
                100000.00,
                100000.00,
                6.5,
                LocalDateTime.now(),
                120,
                "Student Loan that I have to pay off.",
                1,
                4,
                true
        );

        System.out.println(studentLoan);
        System.out.println(studentLoan.getSummary());
        System.out.println(studentLoan.calculateTotalInterest());
        System.out.println(studentLoan.estimateMonthsRemaining());
        ArrayList<LoanPayment> payments = studentLoan.getPaymentSchedule();
        System.out.println("First Payment: " + payments.getFirst().toString() + "\nLast Payment: " + payments.getLast().toString());
        studentLoan.makePayment(1135.48);
        System.out.println(studentLoan.estimateMonthsRemaining());
        System.out.println(studentLoan.getRemainingBalance());
        LoanRepository<Loan> loanRepo = new LoanRepository<>();
        loanRepo.addLoan(studentLoan);
        for (Loan loan : loanRepo.getLoansList()) {
            System.out.println(loan);
        }
        Optional<Loan> foundLoan = loanRepo.getLoanById(1);
        foundLoan.ifPresent(l -> System.out.println("Found: " + l.getDescription()));

        Optional<Loan> loanNotFound = loanRepo.getLoanById(100);
        System.out.println("Not found: " + loanNotFound.isEmpty());

        loanRepo.removeLoanById(1);
        System.out.println(loanRepo.getLoansList().size());
    }
}

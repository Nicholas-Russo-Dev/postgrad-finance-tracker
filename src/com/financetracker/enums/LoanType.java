package com.financetracker.enums;

public enum LoanType {
    PERSONAL(LoanCalculationType.AMORTIZING),
    DEBT_CONSOLIDATION(LoanCalculationType.AMORTIZING),
    MORTGAGE(LoanCalculationType.AMORTIZING),
    HOME_EQUITY(LoanCalculationType.AMORTIZING),
    STUDENT(LoanCalculationType.AMORTIZING),
    AUTO(LoanCalculationType.AMORTIZING),
    SMALL_BUSINESS(LoanCalculationType.AMORTIZING),
    CREDIT_BUILDER(LoanCalculationType.AMORTIZING),
    CREDIT_CARD(LoanCalculationType.REVOLVING);

    private final LoanCalculationType loanCalculationType;

    LoanType(LoanCalculationType loanCalculationType) { this.loanCalculationType = loanCalculationType; }
    public LoanCalculationType getCalculationType() { return loanCalculationType; }
}

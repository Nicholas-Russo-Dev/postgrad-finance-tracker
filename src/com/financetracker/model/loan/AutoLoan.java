package com.financetracker.model.loan;

import com.financetracker.enums.LoanType;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class AutoLoan extends Loan {

    private final String vehicleMake;
    private final String vehicleModel;
    private final int vehicleYear;
    private final boolean isNewVehicle;

    public AutoLoan(
          double principalAmount,
          double currentBalance,
          double annualInterestRate,
          LocalDateTime startDate,
          int loanTerm,
          String description,
          long loanId,

          String vehicleMake,
          String vehicleModel,
          int vehicleYear,
          boolean isNewVehicle
    ) {
        super(principalAmount, currentBalance, annualInterestRate, startDate, loanTerm, description, LoanType.AUTO, loanId);

        if (vehicleMake == null || vehicleModel == null || vehicleMake.isBlank() || vehicleModel.isBlank()) {
            throw new IllegalArgumentException("vehicleMake or vehicleModel cannot be null.");
        }

        if (vehicleYear > LocalDate.now().getYear() || vehicleYear < 1886) {
            throw new IllegalArgumentException("vehicleYear must be no greater than current year or before 1886 (First Car Made).");
        }

        this.vehicleMake = vehicleMake;
        this.vehicleModel = vehicleModel;
        this.vehicleYear = vehicleYear;
        this.isNewVehicle = isNewVehicle;
    }

    public String getVehicleMake() { return vehicleMake; }
    public String getVehicleModel() { return vehicleModel; }
    public int getVehicleYear() { return vehicleYear; }
    public boolean isNewVehicle() { return isNewVehicle; }

    /**
     * Returns a concise summary of this auto loan including
     * balance and vehicle details
     *
     * @return formatted summary string
     */
    @Override
    public String getSummary() {
        return "AUTO LOAN | $" + getRemainingBalance() + " | " + vehicleYear + " " + vehicleMake + " " + vehicleModel;
    }

    @Override
    public String toString() {
        return super.toString() +
                "\nVehicle Make: " + this.vehicleMake +
                "\nVehicle Model: " + this.vehicleModel +
                "\nVehicle Year: " + this.vehicleYear +
                "\nNew Vehicle: " + this.isNewVehicle + "\n";
    }
}

package com.hdfc.bank.models;

public class HomeLoan extends Loan{
    private String propertyAddress;

    public HomeLoan(double loanAmount, int loanId, String customerName) {
        super(loanAmount, loanId, customerName);
    }


    public String getPropertyAddress() {
        return propertyAddress;
    }

    public void setPropertyAddress(String propertyAddress) {
        this.propertyAddress = propertyAddress;
    }

    @Override
    public double calculateEMI() {
        double rate = 0.08; // 8% annual
        int tenure = 20 * 12; // 20 years in months
        double monthlyRate = rate / 12;
        return (getLoanAmount() * monthlyRate * Math.pow(1 + monthlyRate, tenure)) /
                (Math.pow(1 + monthlyRate, tenure) - 1);
    }

    @Override
    public void printDetails() {
        super.printDetails(); // prints common loan info
        System.out.println("Property Address: " + propertyAddress);
    }

    public void applyInsrance(){}

    public void applyInsurance() {
        System.out.println("Default insurance applied for Loan ID: " + getLoanId());
    }

    public void applyInsurance(double premium) {
        System.out.println("Insurance applied with premium ₹" + premium + " for Loan ID: " + getLoanId());
    }
}

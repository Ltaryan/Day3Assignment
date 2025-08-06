package com.hdfc.bank.models;

public abstract class Loan {
     private final int loanId;
     final static String BANK_NAME = "HDFC Life";
     private String customerName;
     private double loanAmount;

    public Loan(double loanAmount, int loanId, String customerName) {
        this.loanAmount = loanAmount;
        this.loanId = loanId;
        this.customerName = customerName;
    }

    public int getLoanId() {
        return loanId;
    }


    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public double getLoanAmount() {
        return loanAmount;
    }

    public void setLoanAmount(double loanAmount) {
        this.loanAmount = loanAmount;
    }

    public abstract double calculateEMI();

    public void printDetails() {
        System.out.println("Loan ID: " + loanId +
                " | Customer: " + customerName +
                " | Type: " + this.getClass().getSimpleName() +
                " | EMI: " + calculateEMI());
    }

    @Override
    public String toString() {
        return "Loan ID: " + loanId +
                " | Customer: " + customerName +
                " | Type: " + this.getClass().getSimpleName() +
                " | EMI: " + calculateEMI();
    }


}

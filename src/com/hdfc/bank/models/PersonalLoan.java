package com.hdfc.bank.models;

public class PersonalLoan extends Loan{
    private String purpose;

    public PersonalLoan(double loanAmount, int loanId, String customerName) {
        super(loanAmount, loanId, customerName);
    }

    public String getPurpose() {
        return purpose;
    }

    public void setPurpose(String purpose) {
        this.purpose = purpose;
    }

    @Override
    public double calculateEMI() {
        double rate = 0.08; // 8% annual
        int tenure = 5 * 12; // 20 years in months
        double monthlyRate = rate / 12;
        return (getLoanAmount() * monthlyRate * Math.pow(1 + monthlyRate, tenure)) /
                (Math.pow(1 + monthlyRate, tenure) - 1);
    }
    @Override
    public void printDetails() {
        super.printDetails(); // prints common loan info
        System.out.println("Purpose: " + purpose);
    }

}

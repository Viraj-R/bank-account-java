package com.uvn.projects.BankAccount;

public class BankWithInterest extends BankAccount{

    private double interestRate ;

    BankWithInterest(int accountNumber, String accountHolderName, double balance , double  interestRate)  {
        super(accountNumber, accountHolderName, balance);
        this.interestRate = interestRate;
    }

    @Override
   public void displayDetails() {
       super.displayDetails();
        System.out.println(" interest Rate " + this.interestRate);
    }
}

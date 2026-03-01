package com.uvn.projects.BankAccount;

public class BankAccount {
    private int accountNumber ;
    private String accountHolderName ;
    private double balance = 0 ;

      BankAccount (int accountNumber , String accountHolderName ,  double  balance  ){
          this.accountNumber = accountNumber;
          this.accountHolderName = accountHolderName;
          this.balance = balance;
    }
    public int getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(int accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getAccountHolderName() {
        return accountHolderName;
    }

    public void setAccountHolderName(String accountHolderName) {
        this.accountHolderName = accountHolderName;
    }


    public double getBalance(){
         return balance;
    }

    public void setBalance(double balance){
        this.balance = balance ;
    };

    public void deposit(double amount){

         balance+=amount;
         System.out.println(" Your current balance is " + balance);

     }
    public void withdraw( double amount ){
         if(balance< amount){
             System.out.println(" You dont have enough money to withdraw : Your balance " + balance);
         }else {
             balance -= amount;
             System.out.println(" withdraw succefull : your current blaance " + balance);
         }
     }

   public void  displayDetails(){
        System.out.println(" Account holder name : " + this.accountHolderName);
        System.out.println(" Account NUmber " + this.accountNumber);
        System.out.println(" balance : " + this.balance);
    }

}

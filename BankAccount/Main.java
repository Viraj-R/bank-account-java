package com.uvn.projects.BankAccount;

public class Main {
    public static void main(String[] args) {
        BankAccount acc1 = new BankAccount( 1 , "Viraj" , 1000 );
        BankWithInterest  acc1WithInterest = new BankWithInterest( 0001 , "Udhav" , 200 , 3.5);

          acc1.displayDetails();
          acc1.deposit(500);
          acc1.withdraw(3000);

        acc1WithInterest.displayDetails();
        acc1WithInterest.setBalance(200);
        acc1WithInterest.deposit(500);
        acc1WithInterest.withdraw(3000);




    }
}

package org.example;

public class BankAccount {
    double balance = 1000;

    void deposit(double amt){
        balance += amt;
    }

    void withdraw(double amt){
        if(amt <= balance) balance -= amt;
    }

    public static void main(String[] args){
        BankAccount acc = new BankAccount();
        acc.deposit(500);
        acc.withdraw(200);
        System.out.println("Balance: " + acc.balance);
    }
}

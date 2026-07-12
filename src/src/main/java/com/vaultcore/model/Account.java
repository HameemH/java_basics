package com.vaultcore.model;

public class Account {

    private String accountNumber;
    private double balance;
    private Customer owner;

    public Account(String accountNumber,
                   double balance,
                   Customer owner) {

        this.accountNumber = accountNumber;
        this.balance = balance;
        this.owner = owner;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public Customer getOwner() {
        return owner;
    }

    public void deposit(double amount) {

        balance += amount;

    }

    public void withdraw(double amount) {

        if (amount <= balance) {

            balance -= amount;

        }

    }

    @Override
    public String toString() {

        return "Account{accountNumber='"
                + accountNumber
                + "', balance="
                + balance
                + ", owner="
                + owner.getName()
                + "}";

    }
}
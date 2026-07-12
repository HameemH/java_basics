package com.vaultcore;

import com.vaultcore.model.Account;
import com.vaultcore.model.Customer;
import com.vaultcore.model.Employee;
import com.vaultcore.model.Person;

public class Main {

    public static void main(String[] args) {



        Customer customer1 = new Customer(
                1L,
                "Hameem",
                "hameem@gmail.com"
        );

        Customer customer2 = new Customer(
                2L,
                "Alice",
                "alice@gmail.com"
        );



        Employee employee1 = new Employee(
                101L,
                "John",
                "Finance",
                50000
        );



        Account account1 = new Account(
                "ACC1001",
                5000,
                customer1
        );

        Account account2 = new Account(
                "ACC1002",
                12000,
                customer2
        );



        System.out.println("\n----- Customers -----");
        System.out.println(customer1);
        System.out.println(customer2);

        System.out.println("\n----- Employee -----");
        System.out.println(employee1);

        System.out.println("\n----- Accounts -----");
        System.out.println(account1);
        System.out.println(account2);

        // ============================
        // Test Polymorphism
        // ============================

        Person person = customer1;

        System.out.println("\n----- Polymorphism -----");
        System.out.println(person);

        // ============================
        // Deposit & Withdraw
        // ============================

        account1.deposit(1000);

        account2.withdraw(2000);

        System.out.println("\n----- Updated Accounts -----");
        System.out.println(account1);
        System.out.println(account2);

    }
}
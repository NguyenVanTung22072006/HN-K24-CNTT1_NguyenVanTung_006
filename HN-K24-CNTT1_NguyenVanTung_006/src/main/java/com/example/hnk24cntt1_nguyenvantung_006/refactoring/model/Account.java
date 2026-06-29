package com.example.hnk24cntt1_nguyenvantung_006.refactoring.model;

public class Account {

    private String owner;
    private String phone;
    private double balance;

    public Account(
            String owner,
            String phone,
            double balance
    ) {
        this.owner = owner;
        this.phone = phone;
        this.balance = balance;
    }

    public double getBalance() {
        return balance;
    }

    public String getPhone() {
        return phone;
    }

    public void withdraw(double amount) {
        balance -= amount;
    }

    public void deposit(double amount) {
        balance += amount;
    }

    @Override
    public String toString() {
        return owner + " | Balance = " + balance;
    }
}
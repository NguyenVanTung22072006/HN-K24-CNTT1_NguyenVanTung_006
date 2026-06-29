package com.example.hnk24cntt1_nguyenvantung_006.refactoring.model;

public class Transaction {

    private Account sender;
    private Account receiver;

    private double amount;
    private double fee;

    private String status;

    public Transaction(
            Account sender,
            Account receiver,
            double amount,
            double fee,
            String status
    ) {
        this.sender = sender;
        this.receiver = receiver;
        this.amount = amount;
        this.fee = fee;
        this.status = status;
    }

    @Override
    public String toString() {

        return "\nTransaction"
                + "\nAmount: " + amount
                + "\nFee: " + fee
                + "\nStatus: " + status;
    }
}
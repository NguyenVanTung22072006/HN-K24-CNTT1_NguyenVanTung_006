package com.example.hnk24cntt1_nguyenvantung_006.refactoring.strategy;

public interface TransferStrategy {

    boolean supports(String type);

    double calculateFee(
            double amount
    );

    void execute();
}
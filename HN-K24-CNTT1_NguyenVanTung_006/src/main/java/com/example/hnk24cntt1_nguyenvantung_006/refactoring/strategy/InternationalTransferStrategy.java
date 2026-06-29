package com.example.hnk24cntt1_nguyenvantung_006.refactoring.strategy;

public class InternationalTransferStrategy
        implements TransferStrategy {

    @Override
    public boolean supports(
            String type
    ) {
        return "INTERNATIONAL".equals(type);
    }

    @Override
    public double calculateFee(
            double amount
    ) {

        return amount * 0.03
                + 50000;
    }

    @Override
    public void execute() {

        System.out.println(
                "Connecting to SWIFT API"
        );
    }
}
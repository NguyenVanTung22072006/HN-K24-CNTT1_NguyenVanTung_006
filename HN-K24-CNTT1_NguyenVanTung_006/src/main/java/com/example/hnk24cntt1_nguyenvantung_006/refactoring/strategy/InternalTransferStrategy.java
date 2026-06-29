package com.example.hnk24cntt1_nguyenvantung_006.refactoring.strategy;

public class InternalTransferStrategy
        implements TransferStrategy {

    @Override
    public boolean supports(
            String type
    ) {
        return "INTERNAL".equals(type);
    }

    @Override
    public double calculateFee(
            double amount
    ) {
        return 0;
    }

    @Override
    public void execute() {

        System.out.println(
                "Processing Internal Transfer"
        );
    }
}
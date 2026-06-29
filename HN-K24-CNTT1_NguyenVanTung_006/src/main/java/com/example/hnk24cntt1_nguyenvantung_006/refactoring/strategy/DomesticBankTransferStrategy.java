package com.example.hnk24cntt1_nguyenvantung_006.refactoring.strategy;

public class DomesticBankTransferStrategy
        implements TransferStrategy {

    @Override
    public boolean supports(
            String type
    ) {
        return "DOMESTIC_BANK".equals(type);
    }

    @Override
    public double calculateFee(
            double amount
    ) {
        return amount * 0.01;
    }

    @Override
    public void execute() {

        System.out.println(
                "Connecting to Napas API"
        );
    }
}
package com.example.hnk24cntt1_nguyenvantung_006.refactoring.service;


import com.example.hnk24cntt1_nguyenvantung_006.refactoring.model.Account;
import com.example.hnk24cntt1_nguyenvantung_006.refactoring.model.Transaction;
import com.example.hnk24cntt1_nguyenvantung_006.refactoring.notification.NotificationService;
import com.example.hnk24cntt1_nguyenvantung_006.refactoring.strategy.TransferStrategy;
import com.example.hnk24cntt1_nguyenvantung_006.refactoring.strategy.TransferStrategyFactory;

public class TransferService {

    private TransferStrategyFactory
            factory;

    private NotificationService
            notification;

    public TransferService(

            TransferStrategyFactory factory,

            NotificationService notification
    ) {

        this.factory =
                factory;

        this.notification =
                notification;
    }

    public Transaction processTransfer(

            Account sender,

            Account receiver,

            double amount,

            String type
    ) {

        if (
                sender.getBalance()
                        < amount
        ) {

            throw new RuntimeException(
                    "Insufficient balance"
            );
        }

        TransferStrategy strategy =
                factory.getStrategy(
                        type
                );

        double fee =
                strategy.calculateFee(
                        amount
                );

        strategy.execute();

        sender.withdraw(
                amount + fee
        );

        receiver.deposit(
                amount
        );

        notification.send(

                sender.getPhone(),

                "Transfer Success"
        );

        return new Transaction(

                sender,

                receiver,

                amount,

                fee,

                "SUCCESS"
        );
    }
}
package com.example.hnk24cntt1_nguyenvantung_006.refactoring;

import java.util.List;

import com.example.hnk24cntt1_nguyenvantung_006.refactoring.model.Account;
import com.example.hnk24cntt1_nguyenvantung_006.refactoring.model.Transaction;
import com.example.hnk24cntt1_nguyenvantung_006.refactoring.notification.NotificationService;
import com.example.hnk24cntt1_nguyenvantung_006.refactoring.notification.PushNotificationService;
import com.example.hnk24cntt1_nguyenvantung_006.refactoring.service.TransferService;
import com.example.hnk24cntt1_nguyenvantung_006.refactoring.strategy.DomesticBankTransferStrategy;
import com.example.hnk24cntt1_nguyenvantung_006.refactoring.strategy.InternalTransferStrategy;
import com.example.hnk24cntt1_nguyenvantung_006.refactoring.strategy.InternationalTransferStrategy;
import com.example.hnk24cntt1_nguyenvantung_006.refactoring.strategy.TransferStrategyFactory;


public class Main {

    public static void main(
            String[] args
    ) {

        TransferStrategyFactory
                factory
                =

                new TransferStrategyFactory(

                        List.of(

                                new InternalTransferStrategy(),

                                new DomesticBankTransferStrategy(),

                                new InternationalTransferStrategy()
                        )
                );



        NotificationService
                notification
                =

                new PushNotificationService();



        TransferService
                service
                =

                new TransferService(

                        factory,

                        notification
                );



        Account sender
                =

                new Account(
                        "Tung",
                        "090999",
                        1000000
                );



        Account receiver
                =

                new Account(
                        "An",
                        "091111",
                        300000
                );



        Transaction result
                =

                service.processTransfer(

                        sender,

                        receiver,

                        100000,

                        "DOMESTIC_BANK"
                );



        System.out.println(
                result
        );

        System.out.println(
                sender
        );

        System.out.println(
                receiver
        );
    }
}
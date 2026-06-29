package com.example.hnk24cntt1_nguyenvantung_006.refactoring.notification;

public class SmsNotificationService
        implements NotificationService {

    @Override
    public void send(
            String receiver,
            String message
    ) {

        System.out.println(
                "[SMS]"
        );

        System.out.println(
                "Send to "
                        + receiver
        );

        System.out.println(
                message
        );
    }
}
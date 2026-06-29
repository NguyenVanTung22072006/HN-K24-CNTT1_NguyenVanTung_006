package com.example.hnk24cntt1_nguyenvantung_006.refactoring.notification;

public class PushNotificationService
        implements NotificationService {

    @Override
    public void send(
            String receiver,
            String message
    ) {

        System.out.println(
                "[PUSH]"
        );

        System.out.println(
                message
        );
    }
}
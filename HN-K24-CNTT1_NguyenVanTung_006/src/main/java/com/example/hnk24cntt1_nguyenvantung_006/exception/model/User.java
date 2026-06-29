package com.example.hnk24cntt1_nguyenvantung_006.exception.model;

public class User {

    private String username;

    private int age;

    public User(
            String username,
            int age
    ) {

        this.username = username;

        this.age = age;
    }

    public String getUsername() {
        return username;
    }

    public int getAge() {
        return age;
    }
}
package com.example.hnk24cntt1_nguyenvantung_006.exception.dto;

public class UserRequest {

    private String username;

    private int age;

    public UserRequest() {
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(
            String username
    ) {
        this.username = username;
    }

    public int getAge() {
        return age;
    }

    public void setAge(
            int age
    ) {
        this.age = age;
    }
}
package com.example.hnk24cntt1_nguyenvantung_006.exception.controller;

import com.example.hnk24cntt1_nguyenvantung_006.exception.dto.UserRequest;
import com.example.hnk24cntt1_nguyenvantung_006.exception.model.User;
import com.example.hnk24cntt1_nguyenvantung_006.exception.service.UserRegistrationService;

import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;

@RestController

@RequestMapping(
        "/api/v1/users"
)

public class UserController {

    private final
    UserRegistrationService
            userService;

    public UserController(

            UserRegistrationService
                    userService
    ) {

        this.userService =
                userService;
    }



    @PostMapping(
            "/register"
    )

    public ResponseEntity<User>

    register(

            @RequestBody
            UserRequest request
    ) {

        User newUser =

                userService
                        .registerUser(
                                request
                        );



        return ResponseEntity
                .ok(
                        newUser
                );
    }
}
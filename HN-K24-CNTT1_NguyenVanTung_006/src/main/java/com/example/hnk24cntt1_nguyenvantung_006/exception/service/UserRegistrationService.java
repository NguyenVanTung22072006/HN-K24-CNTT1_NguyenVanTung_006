package com.example.hnk24cntt1_nguyenvantung_006.exception.service;



import com.example.hnk24cntt1_nguyenvantung_006.exception.dto.UserRequest;
import com.example.hnk24cntt1_nguyenvantung_006.exception.model.User;
import org.springframework.stereotype.Service;

@Service
public class UserRegistrationService {

    public User registerUser(
            UserRequest request
    ) {

        if (
                request.getAge()
                        < 18
        ) {

            throw new IllegalArgumentException(
                    "Tuổi của người dùng phải từ 18 trở lên"
            );
        }



        if (

                request.getUsername()
                        == null

                        ||

                        request.getUsername()
                                .isBlank()
        ) {

            throw new IllegalArgumentException(
                    "Tên đăng nhập không được để trống"
            );
        }



        return new User(

                request.getUsername(),

                request.getAge()
        );
    }
}
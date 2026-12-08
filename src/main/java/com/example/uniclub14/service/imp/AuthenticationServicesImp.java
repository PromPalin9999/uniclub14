package com.example.uniclub14.service.imp;

import com.example.uniclub14.entity.UserEntity;
import com.example.uniclub14.repository.UserRepository;
import com.example.uniclub14.request.SignInRequest;
import com.example.uniclub14.service.AuthenticationServices;
import com.example.uniclub14.utils.JwtUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class AuthenticationServicesImp implements AuthenticationServices {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtils jwtUtils;

    @Override
    public String login(SignInRequest request) {
        List<UserEntity> list = userRepository.findByEmail(request.email());
        String token = "";
        if (!list.isEmpty()) {
            UserEntity userLogined = list.getFirst();
            if (passwordEncoder.matches(request.password(), userLogined.getPassword())) {
                // thanh cong
                token = jwtUtils.generateToken(userLogined.getRole().getName());
            } else {
                System.out.println("Dang nhap that bai");
            }
        } else {
            System.out.println("Dang nhap that bai");
        }

        return token;
    }

}

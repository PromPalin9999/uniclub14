package com.example.uniclub14.controller;


import com.example.uniclub14.request.SignInRequest;
import com.example.uniclub14.response.BaseReponse;
import com.example.uniclub14.service.AuthenticationServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthenticationController {


    @Autowired
    private AuthenticationServices authenticationServices;

    @PostMapping("/sign-in")
    public ResponseEntity<?> signin(@RequestBody SignInRequest request) {
        BaseReponse baseReponse = new BaseReponse();
        baseReponse.setData(authenticationServices.login(request));

        return ResponseEntity.ok(baseReponse);
    }

    @PostMapping("/sign-up")
    public ResponseEntity<?> signup() {

        return ResponseEntity.ok("Hello đăng ký");
    }


}

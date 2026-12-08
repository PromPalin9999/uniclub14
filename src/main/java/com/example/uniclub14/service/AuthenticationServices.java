package com.example.uniclub14.service;

import com.example.uniclub14.request.SignInRequest;

public interface AuthenticationServices {

    String login(SignInRequest request);
}

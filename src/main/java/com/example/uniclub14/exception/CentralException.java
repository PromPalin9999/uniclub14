package com.example.uniclub14.exception;


import com.example.uniclub14.response.BaseReponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class CentralException {


    @ExceptionHandler(exception = {RuntimeException.class})
    public ResponseEntity<?> handleException() {
        BaseReponse baseReponse = new BaseReponse();

        baseReponse.setCode(500);
        baseReponse.setMessage("Lỗi logic code");

        return ResponseEntity.ok(baseReponse);
    }

}

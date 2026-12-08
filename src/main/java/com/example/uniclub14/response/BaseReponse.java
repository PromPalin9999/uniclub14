package com.example.uniclub14.response;


import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BaseReponse {
    private int code = 200;
    private String message = "";
    private Object data;
}

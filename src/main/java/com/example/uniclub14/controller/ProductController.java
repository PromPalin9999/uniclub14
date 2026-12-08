package com.example.uniclub14.controller;

import com.example.uniclub14.request.InsertProductRequest;
import com.example.uniclub14.response.BaseReponse;
import com.example.uniclub14.service.ProductServices;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductServices productServices;

    public ProductController(ProductServices productServices) {
        this.productServices = productServices;
    }

    @PostMapping
    public ResponseEntity<?> insertProduct(InsertProductRequest insertProductRequest) {
        productServices.insertProduct(insertProductRequest);

        BaseReponse baseReponse = new BaseReponse();
        baseReponse.setMessage("");

        return ResponseEntity.ok(baseReponse);
    }

}

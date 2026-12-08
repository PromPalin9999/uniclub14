package com.example.uniclub14.request;

import org.springframework.web.multipart.MultipartFile;

import java.math.BigDecimal;

public record InsertProductRequest(MultipartFile file,
                                   String checkSum,
                                   String productName,
                                   String description,
                                   int idBranch,
                                   int idColor,
                                   int idSize,
                                   int quantity,
                                   BigDecimal price
) {


}

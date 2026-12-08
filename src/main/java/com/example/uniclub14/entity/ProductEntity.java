package com.example.uniclub14.entity;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.Instant;

@Getter
@Setter
@Entity(name = "product")
public class ProductEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private int id;

    private String name;
    private String description;
    private String information;
    private BigDecimal price;
    private Instant createDate;


    @ManyToOne
    @JoinColumn(name = "id_brand")
    private BrandEntity brand;


}

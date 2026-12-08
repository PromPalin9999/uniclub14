package com.example.uniclub14.entity;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.Instant;

@Setter
@Getter
@Entity(name = "variant")
public class VariantEntity {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private int sku;


    private String images;
    private int quantity;
    private BigDecimal price;
    private Instant createDate;

    @ManyToOne
    @JoinColumn(name = "id_product")
    private ProductEntity product;

    @ManyToOne
    @JoinColumn(name = "id_color")
    private ColorEntity color;

    @ManyToOne
    @JoinColumn(name = "id_size")
    private SizeEntity size;


}

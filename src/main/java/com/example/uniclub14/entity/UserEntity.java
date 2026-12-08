package com.example.uniclub14.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@Entity(name = "user")
public class UserEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private int id;
    private String email;
    private String password;
    private String fullName;

    @ManyToOne
    @JoinColumn(name = "role_id")
    private RoleEntity role;
}

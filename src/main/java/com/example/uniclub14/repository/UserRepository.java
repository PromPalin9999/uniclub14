package com.example.uniclub14.repository;


import com.example.uniclub14.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface UserRepository extends JpaRepository<UserEntity, Integer> {

    List<UserEntity> findByEmail(String email);

}

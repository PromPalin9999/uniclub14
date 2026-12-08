package com.example.uniclub14.repository;

import com.example.uniclub14.entity.VariantEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface VariantRepository extends JpaRepository<VariantEntity, Integer> {
}

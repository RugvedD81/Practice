package com.practicSpringBoot.Practice.repository.repository;

import com.practicSpringBoot.Practice.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product,Long> {
}

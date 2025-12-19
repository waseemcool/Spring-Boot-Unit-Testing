package com.kss.learn.springbootunittesting.repository;

import com.kss.learn.springbootunittesting.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepo extends JpaRepository<Product, Integer> {
}
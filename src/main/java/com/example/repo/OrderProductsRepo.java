package com.example.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.model.OrderProducts;

public interface OrderProductsRepo extends JpaRepository<OrderProducts, Integer>{

}

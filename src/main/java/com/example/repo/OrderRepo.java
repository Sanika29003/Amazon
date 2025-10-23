package com.example.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.model.MyOrder;

public interface OrderRepo extends JpaRepository<MyOrder, Integer>{

}

package com.example.repo;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.model.Product;
import com.example.projection.ProductUi;
import com.example.projection.ProductuiBuyer;

public interface ProductRepo extends JpaRepository<Product, Integer>{
	
	// List<Product>findByUserid(int userid); 
	 @Query(value ="select p.id,p.name,p.discription,p.discount,p.price,p.quantity,p.rating,c.name as catName from amz.product p join amz.category c on p.categoryid=c.id where p.userid=?1;\r\n"
	 		+ "\r\n"
	 		+ "" ,nativeQuery = true) 
	 List<ProductUi>findByUserid(int userid); 
	  
	 @Query(value = "select p.id,p.name,p.discription,p.discount,p.price,p.quantity,p.rating,c.name as catName from product p join category c on p.categoryid=c.id where p.id=?1",nativeQuery = true) 
	 ProductUi findbyid(int id); 
	 
	 
	  
	  
	 @Query(value = "SELECT id,name,discription,price,discount,quantity,rating,datediff(now(),date) as days FROM \r\n" 
	   + "product where categoryid=?1 and price>=?2 and price<=?3 and rating>=?4;",nativeQuery = true) 
	 List<ProductuiBuyer>filterById(int id,int minprice,int maxprice,int rating); 
	
	
	  Optional<Product> findById(Integer id);
	  
	  
	  Product findById(int id);
	  


}

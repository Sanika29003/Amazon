package com.example.projection;

import org.springframework.data.jpa.repository.Query;

public interface ProductUi {
	 //id,price,quantity, discription ,rating,category,name,discount
   //id, name, discription, price, quantity, rating, discount, categoryName	
	int getId();
	String getName();
	String getDiscription();
	int getPrice();
	int getQuantity();
	Double getRating();
	Double getDiscount();
	String getCatName();
	
	

}

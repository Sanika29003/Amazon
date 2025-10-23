package com.example.controller;

import java.util.Date;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.model.Product;
import com.example.projection.ProductUi;
import com.example.repo.ProductRepo;

@RestController
@CrossOrigin
@RequestMapping("seller")
public class SellerController {
	@Autowired
	ProductRepo productRepo;
	
	
//	@RequestMapping("addNewProduct") 
//	 public ProductUi addproProduct(@RequestBody Product obj) 
//	 { 
//	  obj.setDate(new Date()); 
//	  Product p= productRepo.save(obj); 
//	  int id=p.getId(); 
//	  return productRepo.findbyid(id); 
//	   
//	 } 
	// @RequestMapping("getAllProducts{userid}") 
	// public List<Product>getAllProducts(@PathVariable int userid){ 
	//  return productRepo.findByUserid(userid); 
	//   
	// } 
	@PostMapping("addNewProduct")
	public ProductUi addproProduct(@RequestBody Product obj)
	{
		 System.out.println("in method");
	        // Add logic to save the product
	        // Return a response with the saved product
		 obj.setDate(new Date());
		 Product p= productRepo.save(obj);
		 int id=p.getId();
		 
		 
	        return  productRepo.findbyid(id);
	}
	
	
	
	 @RequestMapping("getAllProductsui{userid}") 
	 public List<ProductUi>getAllProductsui(@PathVariable int userid){ 
	  return productRepo.findByUserid(userid); 
	   
	 }
}

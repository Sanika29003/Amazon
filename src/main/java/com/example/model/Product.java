package com.example.model;

import java.util.Date;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Product {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	int id;
	String name; //ui user
	int userid;  //ui id
	int price;   //ui
	int quantity;  //ui
	double rating;
	String discription; //ui 
	double discount;   //%discount  //ui user
	int categoryid; 
	Date date;
	
	public Product(int id, String name, int userid, int price, int quantity, double rating, String discription,
			double discount, int categoryid, Date date) {
		super();
		this.id = id;
		this.name = name;
		this.userid = userid;
		this.price = price;
		this.quantity = quantity;
		this.rating = rating;
		this.discription = discription;
		this.discount = discount;
		this.categoryid = categoryid;
		this.date = date;
	}
	public Date getDate() {
		return date;
	}
	public void setDate(Date date) {
		this.date = date;
	}
	public Product() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Product(int id, String name, int userid, int price, int quantity, double rating, String discription,
			double discount, int categoryid) {
		super();
		this.id = id;
		this.name = name;
		this.userid = userid;
		this.price = price;
		this.quantity = quantity;
		this.rating = rating;
		this.discription = discription;
		this.discount = discount;
		this.categoryid = categoryid;
	}
	@Override
	public String toString() {
		return "Product [id=" + id + ", name=" + name + ", userid=" + userid + ", price=" + price + ", quantity="
				+ quantity + ", rating=" + rating + ", discription=" + discription + ", discount=" + discount
				+ ", categoryid=" + categoryid + ", date=" + date + "]";
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getUserid() {
		return userid;
	}
	public void setUserid(int userid) {
		this.userid = userid;
	}
	public int getPrice() {
		return price;
	}
	public void setPrice(int price) {
		this.price = price;
	}
	public int getQuantity() {
		return quantity;
	}
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	public double getRating() {
		return rating;
	}
	public void setRating(double rating) {
		this.rating = rating;
	}
	public String getDiscription() {
		return discription;
	}
	public void setDiscription(String discription) {
		this.discription = discription;
	}
	public double getDiscount() {
		return discount;
	}
	public void setDiscount(double discount) {
		this.discount = discount;
	}
	public int getCategoryid() {
		return categoryid;
	}
	public void setCategoryid(int categoryid) {
		this.categoryid = categoryid;
	}
	

}

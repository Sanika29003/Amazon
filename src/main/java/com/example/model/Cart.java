package com.example.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Cart {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	int id;
	int userid;
	int productid;
	public Cart() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Cart(int id, int userid, int productid) {
		super();
		this.id = id;
		this.userid = userid;
		this.productid = productid;
	}
	@Override
	public String toString() {
		return "Cart [id=" + id + ", userid=" + userid + ", productid=" + productid + "]";
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public int getUserid() {
		return userid;
	}
	public void setUserid(int userid) {
		this.userid = userid;
	}
	public int getProductid() {
		return productid;
	}
	public void setProductid(int productid) {
		this.productid = productid;
	}
	
	

}

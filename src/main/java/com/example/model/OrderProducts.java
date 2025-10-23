package com.example.model;

import java.util.Date;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class OrderProducts {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	int id;
	Date date;
	int orderid;
	int productid;
	double amount;
	public OrderProducts() {
		super();
		// TODO Auto-generated constructor stub
	}
	public OrderProducts(int id, Date date, int orderid, int productid, double amount) {
		super();
		this.id = id;
		this.date = date;
		this.orderid = orderid;
		this.productid = productid;
		this.amount = amount;
	}
	@Override
	public String toString() {
		return "OrderProducts [id=" + id + ", date=" + date + ", orderid=" + orderid + ", productid=" + productid
				+ ", amount=" + amount + "]";
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public Date getDate() {
		return date;
	}
	public void setDate(Date date) {
		this.date = date;
	}
	public int getOrderid() {
		return orderid;
	}
	public void setOrderid(int orderid) {
		this.orderid = orderid;
	}
	public int getProductid() {
		return productid;
	}
	public void setProductid(int productid) {
		this.productid = productid;
	}
	public double getAmount() {
		return amount;
	}
	public void setAmount(double amount) {
		this.amount = amount;
	}
	
	

}

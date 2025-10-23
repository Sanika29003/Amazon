package com.example.model;

import java.util.Date;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class MyOrder {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	int id;
	Date date;
	int userid;
	double amount;
	public MyOrder() {
		super();
		// TODO Auto-generated constructor stub
	}
	public MyOrder(int id, Date date, int userid, double amount) {
		super();
		this.id = id;
		this.date = date;
		this.userid = userid;
		this.amount = amount;
	}
	@Override
	public String toString() {
		return "MyOrder [id=" + id + ", date=" + date + ", userid=" + userid + ", amount=" + amount + "]";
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
	public int getUserid() {
		return userid;
	}
	public void setUserid(int userid) {
		this.userid = userid;
	}
	public double getAmount() {
		return amount;
	}
	public void setAmount(double amount) {
		this.amount = amount;
	}
	
	

}

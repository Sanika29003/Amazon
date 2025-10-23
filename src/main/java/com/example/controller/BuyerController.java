package com.example.controller;

import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.model.Cart;
import com.example.model.MyOrder;
import com.example.model.OrderProducts;
import com.example.model.Product;
import com.example.model.Rating;
import com.example.projection.MyCart;
import com.example.projection.ProductuiBuyer;
import com.example.repo.CartRepo;
import com.example.repo.OrderProductsRepo;
import com.example.repo.OrderRepo;
import com.example.repo.ProductRepo;
import com.example.repo.RatingRepo;
@RestController
@CrossOrigin
@RequestMapping("buyer")
public class BuyerController {
	
	@Autowired
	ProductRepo productRepo;
	
	@Autowired
	RatingRepo ratingRepo;
	
	@Autowired
	CartRepo cartRepo;
	
	@Autowired
	OrderProductsRepo orderProductsRepo;
	
	@Autowired
	OrderRepo orderRepo;
	
	@RequestMapping("placeOrder{id}")
	public int placeOrder(@PathVariable int id, @RequestBody int[][]a)
	{
		try
		{
			MyOrder order=new MyOrder();
			order.setDate(new Date());
			order.setUserid(id);
			order=orderRepo.save(order);
			
			double totalamount=0;
			for(int i=0;i<a.length;i++)
			{
				int a1[]=a[i];
				int cartid=a1[0];
				int quantity=a1[1];
				System.out.println(cartid);
				System.out.println(quantity);
				
				
				Cart cart=cartRepo.findById(cartid).get();
				int productid=cart.getProductid();
				Product product=productRepo.findById(productid);
				OrderProducts obj=new OrderProducts();
				
				
				
				double amount=product.getPrice()*quantity;
				amount=amount-(amount*product.getDiscount()/100);
				obj.setAmount(amount);
				
				
				
				totalamount+=amount;
				obj.setDate(new Date());
				obj.setOrderid(order.getId());
				obj.setProductid(productid);
				orderProductsRepo.save(obj);
				
				
				cartRepo.delete(cart);
				
			}
			order.setAmount(totalamount);
			orderRepo.save(order);
			
			
			return 1;
		}
		catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
			return 0;
		}
	}
	
	
	@RequestMapping("deleteFromCart{id}")
	public int deleteFromCart(@PathVariable int id)
	{
		
		try
		{
			
	
			cartRepo.deleteById(id);
			System.out.println("delete"+id);
		}
		catch(Exception e)
		{
			e.printStackTrace();
			return 0;
			
		}
		return 1;
	}
	
	
	@RequestMapping("getAllCart{userid}")
	public List<MyCart> getAllCat(@PathVariable int userid)
	{
	//System.out.println(cartRepo.getAll(userid));
		
		try
		{
			int count=cartRepo.countByUserid(userid);
			if(count==0)
			{
				return null;
			}
		}
		catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
			return null;
		}
		return cartRepo.getAll(userid);
		
	}
	
	
	@RequestMapping("addToCart{productid}and{userid}")
	public int addToCart( @PathVariable int  productid,@PathVariable  int userid)
	{
		System.out.println("1");
		try
		{
			int count=cartRepo.countByProductidAndUserid(productid, userid);
			if(count==1)
			{
				return 1;
			
			}
			else if(count==0)
			{
				System.out.println("2");
				Cart cart=new Cart();
				cart.setProductid(productid);
				cart.setUserid(userid);
				cartRepo.save(cart);
				return 2;
						
			}
			else
			{
				return 0;
			}
		}
		catch(Exception e)
		{
			e.printStackTrace();
			return 0;
		}
		
	}
	

	
	
	
	@RequestMapping("filterbyid")
	public List<ProductuiBuyer>filterByid(@RequestBody int a[])
	{
		return productRepo.filterById(a[0], a[1], a[2], a[3]);
	}
	
	@RequestMapping("GiveStar{productid}and{userid}and{star}")
	public int giveRating(@PathVariable int productid, @PathVariable int userid, @ PathVariable int star)
	{
		int cnt=ratingRepo.countByProductidAndUserid(productid, userid);
		if(cnt==0)
		{
			Rating r =new Rating();
			r.setDate(new Date());
			r.setProductid(productid);
			r.setStar(star);
			r.setUserid(userid);
			ratingRepo.save(r);
			  //newly added
		}
		else if(cnt==1)
		{
			Rating r1=ratingRepo.findByProductidAndUserid(productid, userid);
			r1.setDate(new Date());
			r1.setStar(star);
			ratingRepo.save(r1);
			
		}
		else
		{
			return 0;  //error
		}
		Product p=productRepo.findById(productid);
		double a=ratingRepo.calculateAvg(productid);
		p.setRating(a);
		productRepo.save(p);
		return 2;
	}
	

}

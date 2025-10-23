package com.example.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.model.Cart;
import com.example.projection.MyCart;

public interface CartRepo extends JpaRepository<Cart, Integer>{
	
	int countByUserid(int userid);
	
	int countByProductidAndUserid(int productid, int userid);
	
	@Query(value="select c.id,p.name,p.price,p.quantity,p.discount from product As p join cart As c on p.id=c.productid where c.userid=?1", nativeQuery = true )
	List<MyCart> getAll(int userid);//this is cartid

}

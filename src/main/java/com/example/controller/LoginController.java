package com.example.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.model.LoginReturn;
import com.example.model.User;
import com.example.repo.UserRepo;

@RestController
@CrossOrigin
@RequestMapping("/login")
public class LoginController {
	@Autowired
	UserRepo userRepo;
	
	@RequestMapping("getUsername{id}")
	public String[] getName(@PathVariable int id)
	{
		User user=userRepo.findById(id).get();
		String [] sa=new String[1];
		sa[0]=user.getUsername();
		return sa;
	}
	
	
	@RequestMapping("/log")
	public LoginReturn login(@RequestBody  String [] sa)
    {
   	 if(sa==null)
   		 return new LoginReturn(-1, -1 ,"courrptdata");
   	 String username=sa[0];
   	 if(username==null || username.length()<1)
   		 return new LoginReturn(-1, -1, "EnterUsername");
   	 
   	 String password=sa[1];
   	 if(password==null || password.length()<1)
   		 return new LoginReturn(-1, -1, "EnterPassword");
   	 
   	 int count= userRepo.countByUsername(username);
   	 
   	 if(count==0)
   		 return new LoginReturn(-1, -1, "username wrong");
   	 
   	 if(count>1)
   		 return new LoginReturn(-1, -1, "Something is wrong with username please check Once!!");
   	 
   	 User user=userRepo.findByUsername(username);
   	 
   	 if(user.getPassword().equals(password)) {
   		 System.out.println(user.getId()+" "+user.getAccountType());
   		    return new LoginReturn(user.getId(), user.getAccountType(), null);
   		} else {
   		    return new LoginReturn(-1, -1, "Wrong password");
   		}
    }}


	
	



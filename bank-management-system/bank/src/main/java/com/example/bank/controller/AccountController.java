package com.example.bank.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import com.example.bank.entity.*;
import com.example.bank.service.*;

@RestController
public class AccountController {
	
	@Autowired
	AccountService as;
	
	@PostMapping("/save")
	public Account get1(@RequestBody Account a)
	{
		return as.createaccount(a);
	}

	@GetMapping("/select")
	public List<Account> get2()
	{
		return as.getallaccount();
	}
	
	@PutMapping("/deposit/{id}/{amount}")
	public Account get2(@PathVariable int id,@PathVariable double amount,Account a)
	{
		return as.deposit(id, amount);
	}
}

package com.example.bank.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.bank.entity.*;
import com.example.bank.dao.*;

import java.time.LocalDateTime;
import java.util.*;

@Service
public class AccountService {
	
	@Autowired
	AccountRepo ar;
	@Autowired
	TransactionRepo tr;
	
	public Account createaccount(Account a)
	{
		return ar.save(a);
	}
	
	public List<Account> getallaccount()
	{
		return ar.findAll();
	}
	
	public Account deposit(int id,double amount)
	{
		Account ac=ar.findById(id).orElse(null);
		if(ac!=null)
		{
			ac.setBalance(ac.getBalance()+amount);
			Transaction ta=new Transaction();
			ta.setTransactiontype("Deposit");
			ta.setTransactiondate(LocalDateTime.now());
			ta.setAcc(ac);
			tr.save(ta);//transaction save
			return ar.save(ac);//account save
		}
		else
		{
			return null;
		}
	}

}

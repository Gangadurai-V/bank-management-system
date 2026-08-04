package com.example.bank.entity;

import java.time.LocalDateTime;

import jakarta.persistence.*;

@Entity
public class Transaction {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	int id;
	String transactiontype;
	double amount;
	LocalDateTime transactiondate;
	@ManyToOne
	@JoinColumn(name="account_id")
	Account acc;
	public Transaction() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Transaction(String transactiontype, double amount, LocalDateTime transactiondate, Account acc) {
		super();
		this.transactiontype = transactiontype;
		this.amount = amount;
		this.transactiondate = transactiondate;
		this.acc = acc;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getTransactiontype() {
		return transactiontype;
	}
	public void setTransactiontype(String transactiontype) {
		this.transactiontype = transactiontype;
	}
	public double getAmount() {
		return amount;
	}
	public void setAmount(double amount) {
		this.amount = amount;
	}
	public LocalDateTime getTransactiondate() {
		return transactiondate;
	}
	public void setTransactiondate(LocalDateTime transactiondate) {
		this.transactiondate = transactiondate;
	}
	public Account getAcc() {
		return acc;
	}
	public void setAcc(Account acc) {
		this.acc = acc;
	}
	
	
	

}

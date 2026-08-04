package com.example.bank.dao;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.bank.entity.*;

public interface CustomerRepo extends JpaRepository<Customer,Integer>{

}

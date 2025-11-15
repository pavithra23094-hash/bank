package com.Bank.Dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.Bank.Entity.BankEntity;
import com.Bank.Repository.BankRepository;

@Repository
public class BankDao {
@Autowired
BankRepository mr;
public String postAll(BankEntity a) {
	mr.save(a);
	return "Saved Successfully";
}
public List<BankEntity>getAll() {
	return mr.findAll();
}
}








package com.Bank.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Bank.Dao.BankDao;
import com.Bank.Entity.BankEntity;

@Service
public class BankService {
@Autowired
BankDao md;
public String postAll(BankEntity a) {
	return md.postAll(a);
}
public List<BankEntity>getAll() {
	return md.getAll();
}
}

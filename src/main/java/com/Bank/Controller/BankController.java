package com.Bank.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Bank.Entity.BankEntity;
import com.Bank.Service.BankService;

@RestController
@RequestMapping(value="/bank/api")
public class BankController {
@Autowired
BankService ms;
@PostMapping(value="/postvalue")
public String postAll(@RequestBody BankEntity a) {
return ms.postAll(a);
}
@GetMapping("/getvalue")
public List<BankEntity>getAll() {
	return ms.getAll();
}
}

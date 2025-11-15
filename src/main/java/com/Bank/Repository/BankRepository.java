package com.Bank.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Bank.Entity.BankEntity;

public interface BankRepository extends JpaRepository<BankEntity,Integer> {

}

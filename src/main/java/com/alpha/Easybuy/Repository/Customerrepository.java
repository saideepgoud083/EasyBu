package com.alpha.Easybuy.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.alpha.Easybuy.Entity.Carrier;
import com.alpha.Easybuy.Entity.Customer;

@Repository
public interface Customerrepository extends  JpaRepository<Customer,Integer>{

	

	Customer findByMobnum(long mobnum);

}

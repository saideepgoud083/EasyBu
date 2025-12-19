package com.alpha.Easybuy.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.alpha.Easybuy.Entity.Address;
import com.alpha.Easybuy.Entity.Carrier;
@Repository
public interface Addressrepository  extends  JpaRepository<Address,Integer>{

	
}

package com.alpha.Easybuy.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.alpha.Easybuy.Entity.Admin;
import com.alpha.Easybuy.Entity.Carrier;

@Repository
public interface carrierRepository extends  JpaRepository<Carrier,Integer>{

	

	Carrier findBycarriemobnum(long carriemobnum);

	

}

package com.alpha.Easybuy.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.alpha.Easybuy.Entity.Admin;

@Repository
public interface Adminrepository extends JpaRepository<Admin,Integer> {



	Admin findByMobnum(long l);

	

}

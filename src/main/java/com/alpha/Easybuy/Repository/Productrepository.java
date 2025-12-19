package com.alpha.Easybuy.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;


import com.alpha.Easybuy.Entity.Product;

public interface Productrepository extends JpaRepository<Product,Integer> {

	List<Product> findByavailabilitystatus(String availabilitystatus);

}

package com.alpha.Easybuy.Exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.alpha.Easybuy.Entity.Admin;
import com.alpha.Easybuy.Responcestructure.Responcestructure;


@RestControllerAdvice
public class globalexceptions {

	@ExceptionHandler(Adminnotfound.class)
	public ResponseEntity<Responcestructure<String>> studentnotfound() {
		
		 Responcestructure<String> rs = new  Responcestructure<String>();
		rs.setStatuescode(HttpStatus.NOT_FOUND.value());
		rs.setMassage("admin  not found");
		rs.setData("admin not found");
		
		return  new ResponseEntity< Responcestructure<String>>(rs,HttpStatus.NOT_FOUND);
	}
	
	
	
	

	@ExceptionHandler(productnotfound.class)
	public ResponseEntity<Responcestructure<String>> productnotfound() {
		
		 Responcestructure<String> rs = new  Responcestructure<String>();
		rs.setStatuescode(HttpStatus.NOT_FOUND.value());
		rs.setMassage("product  not found");
		rs.setData("product not found");
		
		return  new ResponseEntity< Responcestructure<String>>(rs,HttpStatus.NOT_FOUND);
	}
	
	
	
	
	
	
	
	
	
	
	
	
}

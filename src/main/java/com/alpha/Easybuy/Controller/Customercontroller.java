
package com.alpha.Easybuy.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.alpha.Easybuy.Dto.AdminDto;
import com.alpha.Easybuy.Dto.Customerdto;
import com.alpha.Easybuy.Entity.Address;
import com.alpha.Easybuy.Entity.Admin;
import com.alpha.Easybuy.Entity.Customer;
import com.alpha.Easybuy.Entity.Product;
import com.alpha.Easybuy.Responcestructure.Responcestructure;
import com.alpha.Easybuy.Service.customerservice;

@RestController
public class Customercontroller {

    @Autowired
	private customerservice cs ;
	
	

	@PostMapping("/customer/regcustomer")
	public ResponseEntity<Responcestructure<Customer>> savecustomer(@RequestBody Customerdto cdto ) {
		
		
		return cs.savecustomer(cdto);
		
	}
	

	@PostMapping("/customer/addadress")
	public ResponseEntity<Responcestructure<Customer>> addcustomeradress(@RequestParam long mobnum ,@RequestBody Address adress ) {
		
		
		return cs.addcustomeradress(mobnum,adress);
		
	}
	
	
	
	@DeleteMapping("/customer/deleteaddress")
	public ResponseEntity<Responcestructure<Customer>> deletecustomeradress(@RequestParam long mobnum ,@RequestParam int adressid ) {
		
		
		return cs.deletecustomeradress(mobnum,adressid);
		
	}
	
	
	
	
	
	
	@GetMapping("/customer/seeallavilableproduct")
	public ResponseEntity<Responcestructure<List<Product>>> seeallavilableproduct(@RequestParam String availabilitystatus) {
		
		return cs.seeallavilableproduct(availabilitystatus);
		
		
	}
	
	
	
	

	@PostMapping("/customer/addproducttocart")
	public ResponseEntity<Responcestructure<Product>> addproducttocart(@RequestParam long mobnum ,@RequestParam  int id  ) {
		
		return cs.addproducttocart(mobnum,id);
		
		
	}
	
	
	
}

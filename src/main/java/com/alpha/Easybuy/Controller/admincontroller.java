package com.alpha.Easybuy.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.alpha.Easybuy.Dto.AdminDto;
import com.alpha.Easybuy.Dto.productdto;
import com.alpha.Easybuy.Entity.Address;
import com.alpha.Easybuy.Entity.Admin;
import com.alpha.Easybuy.Entity.Product;
import com.alpha.Easybuy.Responcestructure.Responcestructure;
import com.alpha.Easybuy.Service.adminservice;

@RestController
public class admincontroller {
         @Autowired
	private   adminservice adminservice ;
	
	@PostMapping("/regadmin")
	public ResponseEntity<Responcestructure<Admin>> saveadmin(@RequestBody AdminDto adto ) {
		
		
		return adminservice.saveadmin(adto);
		
	}
	
	
	
	
	
	@PutMapping("/addnewadresstoadmin")
	public ResponseEntity<Responcestructure<Admin>> addaddressadmin(@RequestParam long mobnum ,@RequestBody Address address ) {
		
		
		return adminservice.addadressadmin(mobnum ,address);
		
	}
	

	@DeleteMapping("/deletadmin")
	public String deleteadmin(@RequestParam long mobnum) {
		return adminservice.deleteadmin(mobnum);
		
	}
	
	

	@DeleteMapping("/deletadminbyid")
	public String deleteadmin(@RequestParam int id) {
		return adminservice.deleteadmindyid(id);
		
	}
	
	
	
	
	
	
	@DeleteMapping("/updateadmin/deleteaddress")
	public ResponseEntity<Responcestructure<Admin>> deleteAddress(
	        @RequestParam long mobnum,
	        @RequestParam int adressid) {

	    return adminservice.deleteAddress(mobnum, adressid);
	}

	
	

		
	@PostMapping("/admin/addnewproduct")
	public ResponseEntity<Responcestructure<Product>> addNewProduct(
	        @RequestBody productdto dto) {

	    return adminservice.addNewProduct(dto);
	}

	
	
	
	
@GetMapping("/admin/findallproduct")
public ResponseEntity<Responcestructure<List<Product>>> allproduct(
        ) {

    return adminservice.findallproduct();
}


@PostMapping("/admin/updateproductavaliblictysatus")
public ResponseEntity<Responcestructure<Product>> updateproductavaliblictysatus(
    @RequestParam int id ,  @RequestParam  String status) {

return adminservice.updateproductavaliblictysatus(id,status);
}

	
	
	
	
}

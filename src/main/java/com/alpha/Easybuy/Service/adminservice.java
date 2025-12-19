package com.alpha.Easybuy.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.alpha.Easybuy.Dto.AdminDto;
import com.alpha.Easybuy.Dto.productdto;
import com.alpha.Easybuy.Entity.Address;
import com.alpha.Easybuy.Entity.Admin;
import com.alpha.Easybuy.Entity.Product;
import com.alpha.Easybuy.Exception.Adminnotfound;
import com.alpha.Easybuy.Exception.Drivernotfound;
import com.alpha.Easybuy.Exception.productnotfound;
import com.alpha.Easybuy.Repository.Adminrepository;
import com.alpha.Easybuy.Repository.Productrepository;
import com.alpha.Easybuy.Responcestructure.Responcestructure;




@Service
public class adminservice {
	
	@Autowired
	private Adminrepository ar ;
	@Autowired
	private  Productrepository pr ;

	public ResponseEntity<Responcestructure<Admin>> saveadmin(AdminDto adto) {
		// TODO Auto-generated method stub
		Admin admin = new Admin();
		
		admin.setName(adto.getName());
		admin.setMobnum(adto.getMobnum());
		admin.setEmail(adto.getEmail());
            Admin ad = ar.save(admin);
            Responcestructure<Admin> rs = new Responcestructure<Admin>();
    		rs.setStatuescode(HttpStatus.CREATED.value());
    		rs.setMassage("Admin Created sucessfully");
    		rs.setData(ad);
    		return new ResponseEntity<Responcestructure<Admin>>(rs,HttpStatus.CREATED);

		
		
	}

	public ResponseEntity<Responcestructure<Admin>> addadressadmin(long mobnum, Address address) {
		// TODO Auto-generated method stub
	Admin admin =	ar.findByMobnum((mobnum));
		
		 if(admin==null) {
			 
			 throw new Adminnotfound();
		 }
		
		 
		 List<Address> list = new ArrayList<>();
		 list.add(address);

		 admin.setAddresslist(list);
   
	Admin a =	 ar.save(admin);
	 Responcestructure<Admin> rs = new Responcestructure<Admin>();
		rs.setStatuescode(HttpStatus.OK.value());
		rs.setMassage("Admin address updated sucessfully");
		rs.setData(a);
		return new ResponseEntity<Responcestructure<Admin>>(rs,HttpStatus.OK);

		 
		 
		
	}

	public String deleteadmin(long mobnum) {
	
		Admin admin =	ar.findByMobnum((mobnum));
		
		 if(admin==null) {
			 
			 throw new Adminnotfound();
		 }
		
	ar.delete(admin);
		 
		 
		return "delete admin sucessfully";
		
	}

	
	
	

	public ResponseEntity<Responcestructure<Admin>> deleteAddress(long mobnum, int adressid) {

	    Admin admin = ar.findByMobnum(mobnum);

	 if(admin==null) {
			 
			 throw new Adminnotfound();
		 }
		

	    List<Address> addresses = admin.getAddresslist();

	    Address addressToDelete = null;

	    for (Address a : addresses) {
	        if (a.getId() == adressid) {
	            addressToDelete = a;

	        }
	    }

	   
	    addresses.remove(addressToDelete);

	    ar.save(admin);

	    Responcestructure<Admin> rs = new Responcestructure<>();
	    rs.setStatuescode(HttpStatus.OK.value());
	    rs.setMassage("Address deleted successfully");
	    rs.setData(admin);

	    return new ResponseEntity<>(rs, HttpStatus.OK);
	}

	
	
	
	
	
	
	
	
	public String deleteadmindyid(int id) {

		Optional<Admin> admin =	ar.findById(id);
		Admin aa = admin.get();
		
		
	 if(admin==null) {
			 
			 throw new Adminnotfound();
		 }
		
	ar.delete(aa);
		 
		 
		return "delete admin sucessfully";
		
		
		
	}

	
	

	    public ResponseEntity<Responcestructure<Product>> addNewProduct(productdto dto) {

	        Product p = new Product();
	        p.setProductname(dto.getName());
	        p.setPquantity(dto.getPquantity());
	        p.setCatagory(dto.getCatagory());
	        p.setPriceperunit(dto.getPriceperunit());
	        p.setBrandname(dto.getBrandname());
	        p.setPdesription(dto.getDesription());

	        Product saved = pr.save(p);

	        Responcestructure<Product> rs = new Responcestructure<>();
	        rs.setStatuescode(HttpStatus.CREATED.value());
	        rs.setMassage("Product added successfully");
	        rs.setData(saved);

	        return new ResponseEntity<>(rs, HttpStatus.CREATED);
	    }

	    public ResponseEntity<Responcestructure<List<Product>>> findallproduct() {

	        List<Product> plist = pr.findAll();

	        Responcestructure<List<Product>> rs = new Responcestructure<>();
	        rs.setStatuescode(HttpStatus.OK.value());
	        rs.setMassage("Product list fetched successfully");
	        rs.setData(plist);

	        return new ResponseEntity<>(rs, HttpStatus.OK);
	    }

		public ResponseEntity<Responcestructure<Product>> updateproductavaliblictysatus(int id, String status) {
			
		Product p =	pr.findById(id).orElseThrow(()-> new productnotfound());
			
					
			
		p.setAvailabilitystatus(status);
			
			
		
		Product savedproduct  =pr.save(p);
		
		 Responcestructure<Product> rs = new Responcestructure<>();
	        rs.setStatuescode(HttpStatus.OK.value());
	        rs.setMassage("Product updated successfully");
	        rs.setData(savedproduct);

		
			
			return new ResponseEntity<>(rs, HttpStatus.OK) ;
		}

	}


	


package com.alpha.Easybuy.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.alpha.Easybuy.Dto.Customerdto;
import com.alpha.Easybuy.Entity.Address;
import com.alpha.Easybuy.Entity.Customer;
import com.alpha.Easybuy.Entity.Product;
import com.alpha.Easybuy.Exception.Adminnotfound;
import com.alpha.Easybuy.Exception.CarrierNotFoundException;

import com.alpha.Easybuy.Repository.Addressrepository;
import com.alpha.Easybuy.Repository.Customerrepository;
import com.alpha.Easybuy.Repository.Productrepository;
import com.alpha.Easybuy.Responcestructure.Responcestructure;

@Service
public class customerservice {
    @Autowired
	private Customerrepository cr ;
    @Autowired
    private  Addressrepository  ar ;
    
    @Autowired
    private Productrepository pr ;

	public ResponseEntity<Responcestructure<Customer>> savecustomer(Customerdto cdto) {
		
		
		Customer c = new Customer();
		c.setName(cdto.getName());
		c.setMobnum(cdto.getMobnum());
		c.setEmail(cdto.getEmail());
		
		Customer savedcustomer=cr.save(c);
		

		 Responcestructure<Customer> rs = new Responcestructure<>();
	        rs.setStatuescode(HttpStatus.CREATED.value());
	        rs.setMassage("Customer regesited successfully");
	        rs.setData(savedcustomer);

		
			
			return new ResponseEntity<>(rs, HttpStatus.OK) ;
		
		
		
	}

	

	public ResponseEntity<Responcestructure<Customer>> addcustomeradress(long mobnum, Address adress) {
		// TODO Auto-generated method stub
		
		
		Customer c = cr.findByMobnum(mobnum);
		

		 if(c==null) {
			 
			
		 }
		

		    
		    if (c.getAddreslist() == null) {
		        c.setAddreslist(new ArrayList<>());
		    }

		    c.getAddreslist().add(adress);

		 
		 Customer savedcustomer = cr.save(c);
		 
		 
		 Responcestructure<Customer> rs = new Responcestructure<>();
	        rs.setStatuescode(HttpStatus.CREATED.value());
	        rs.setMassage("Customer Address add successfully");
	        rs.setData(savedcustomer);

		
			
			return new ResponseEntity<>(rs, HttpStatus.OK) ;
		
		
		
	 
	}



	
	
	public ResponseEntity<Responcestructure<Customer>> deletecustomeradress(long mobnum, int adressid) {
	      Customer c = cr.findByMobnum(mobnum);
	      
	      if (c == null) {
	          throw new CarrierNotFoundException();
	      }
	      Address addressToDelete = null;
	     List<Address> ad = c.getAddreslist();
		
	     for(Address a : ad) {
	    	 
	    	 if(a.getId()==adressid) {
	    		 
	             addressToDelete = a;
	             break;

	    	 }
	    	 
	    	 
	    	 
	     }
	     ad.remove(addressToDelete); 
	     ar.delete(addressToDelete);
   	  
   	  Customer updatedCustomer = cr.save(c);
   	  Responcestructure<Customer> rs = new Responcestructure<>();
   	    rs.setStatuescode(HttpStatus.OK.value());
   	    rs.setMassage("Customer address deleted successfully");
   	    rs.setData(updatedCustomer);
		
   	   return new ResponseEntity<>(rs, HttpStatus.OK);
	}



	public ResponseEntity<Responcestructure<List<Product>>> seeallavilableproduct(String availabilitystatus) {
	
		  
		
	List<Product> productlst =	pr.findByavailabilitystatus(availabilitystatus);
		
	
	  Responcestructure<List<Product>> rs = new Responcestructure<>();
 	    rs.setStatuescode(HttpStatus.OK.value());
 	    rs.setMassage("product are in avaliable");
 	    rs.setData(productlst);
		
		
		return new ResponseEntity<>(rs, HttpStatus.OK) ;
		
		
		
		
	}



	public ResponseEntity<Responcestructure<Product>> addproducttocart(long mobnum, int id) {
		// TODO Auto-generated method stub
		

		Customer c = cr.findByMobnum(mobnum);
		

		 if(c==null) {
			 
		
		 }
		
		  Product p = pr.findById(id)
                  .orElseThrow(() -> new RuntimeException("Product not found"));

		
		c.getCart().add(p);
		
		Customer addedcart =cr.save(c);
		 
		  Responcestructure<Product> rs = new Responcestructure<>();
	   	    rs.setStatuescode(HttpStatus.OK.value());
	   	    rs.setMassage("Customer address deleted successfully");
		   	 rs.setData(p);
				
	   	   return new ResponseEntity<>(rs, HttpStatus.OK);
		
		 
		
	}



	public ResponseEntity<Responcestructure<List<Product>>> seecart(long mobnum) {
		return null;
		
		
		
		
	}

	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}


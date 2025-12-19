package com.alpha.Easybuy.Service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.alpha.Easybuy.Dto.Carrierdto;
import com.alpha.Easybuy.Entity.Admin;
import com.alpha.Easybuy.Entity.Carrier;
import com.alpha.Easybuy.Exception.Adminnotfound;
import com.alpha.Easybuy.Exception.CarrierNotFoundException;
import com.alpha.Easybuy.Repository.carrierRepository;
import com.alpha.Easybuy.Responcestructure.Responcestructure;

@Service
public class Carrierservice {
    @Autowired
	private carrierRepository cr ;

	public ResponseEntity<Responcestructure<Carrier>> regcarrier(Carrierdto cdto) {
		
		
Carrier c = new Carrier();
		
		c.setCarriername(cdto.getName());
		c.setCarriemobnum(cdto.getMobnum());
		c.setEmail(cdto.getMailid());
            Carrier cc = cr.save(c);
            Responcestructure<Carrier> rs = new Responcestructure<Carrier>();
    		rs.setStatuescode(HttpStatus.CREATED.value());
    		rs.setMassage("Carrier Created sucessfully");
    		rs.setData(cc);
    		return new ResponseEntity<Responcestructure<Carrier>>(rs,HttpStatus.CREATED);

		
	}
	
	
	
	
	    public ResponseEntity<Responcestructure<Carrierdto>> findCarrierByMobnum(long carriemobnum) {

	        Carrier carrier = cr.findBycarriemobnum(carriemobnum);

	        if (carrier == null) {
	            throw new CarrierNotFoundException();
	        }

	        // Entity → DTO conversion
	        Carrierdto dto = new Carrierdto();
	        dto.setName(carrier.getCarriername());
	        dto.setMobnum(carrier.getCarriemobnum());
	        dto.setMailid(carrier.getEmail());
            
	        Responcestructure<Carrierdto> rs = new Responcestructure<>();
	        rs.setStatuescode(HttpStatus.OK.value());
	        rs.setMassage("Carrier found successfully");
	        rs.setData(dto);

	        return new ResponseEntity<>(rs, HttpStatus.OK);
	    }
	    
	    
	    public ResponseEntity<Responcestructure<String>> deleteCarrierByMobnum(long carriemobnum) {

	        Carrier carrier = cr.findBycarriemobnum(carriemobnum);

	        if (carrier == null) {
	            throw new CarrierNotFoundException();
	        }

	        cr.delete(carrier);

	        Responcestructure<String> rs = new Responcestructure<>();
	        rs.setStatuescode(HttpStatus.OK.value());
	        rs.setMassage("Carrier deleted successfully");
	        rs.setData("Deleted carrier with mobile number: " + carriemobnum);

	        return new ResponseEntity<>(rs, HttpStatus.OK);
	    }




		public String deleteCarrierByid(int id) {
			// TODO Auto-gener
			Optional<Carrier> c =	cr.findById(id);
			Carrier aa = c.get();
			
			
		 if(c==null) {
				 
				 throw new CarrierNotFoundException();
			 }
			
		cr.delete(aa);
			 
			 
			return "delete admin sucessfully";
		
		}

	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	}



	
	
	
	
	
	
	


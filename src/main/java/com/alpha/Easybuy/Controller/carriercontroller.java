package com.alpha.Easybuy.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.alpha.Easybuy.Dto.Carrierdto;
import com.alpha.Easybuy.Entity.Carrier;
import com.alpha.Easybuy.Responcestructure.Responcestructure;
import com.alpha.Easybuy.Service.Carrierservice;

@RestController
public class carriercontroller {
   @Autowired
	private Carrierservice cs ;
	
	
   @PostMapping("/regcarrier")
   public ResponseEntity<Responcestructure<Carrier>> regcarrier(@RequestBody Carrierdto cdto) {
	   
	 return  cs.regcarrier(cdto);
	   
	   
   }
   
   @GetMapping("/admin/findcarier")
   public ResponseEntity<Responcestructure<Carrierdto>> findCarrier(
           @RequestParam long carriemobnum) {

       return cs.findCarrierByMobnum(carriemobnum);
   }

   
   
   @DeleteMapping("/admin/deletecarier")
   public ResponseEntity<Responcestructure<String>> deleteCarrier(
           @RequestParam long carriemobnum) {

       return cs.deleteCarrierByMobnum(carriemobnum);
   }

   
   
   @DeleteMapping("/admin/deletecarierbyid")
   public String deleteCarrierbyid(
           @RequestParam int id ) {

       return cs.deleteCarrierByid(id);
   }

   
   
   
   
   
   
   
}

package com.alpha.Easybuy.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Address {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
private int id ;
	
	private String city;
	private int pincode;
	private String state ;
	private String country;
	private String adressDescription;
	private long mobnum;
	private String addresstype ;
	public Address() {
		super();
	}
	public Address(String city, int pincode, String state, String country,
			String adressDescription, long mobnum, String addresstype) {
		super();
		
		
		this.city = city;
		this.pincode = pincode;
		this.state = state;
		this.country = country;
		this.adressDescription = adressDescription;
		this.mobnum = mobnum;
		this.addresstype = addresstype;
	}
	
	
	public int getId() {
		return id;
	}
	
	
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public int getPincode() {
		return pincode;
	}
	public void setPincode(int pincode) {
		this.pincode = pincode;
	}
	public String getState() {
		return state;
	}
	public void setState(String state) {
		this.state = state;
	}
	public String getCountry() {
		return country;
	}
	public void setCountry(String country) {
		this.country = country;
	}
	public String getAdressDescription() {
		return adressDescription;
	}
	public void setAdressDescription(String adressDescription) {
		this.adressDescription = adressDescription;
	}
	public long getMobnum() {
		return mobnum;
	}
	public void setMobnum(long mobnum) {
		this.mobnum = mobnum;
	}
	public String getAddresstype() {
		return addresstype;
	}
	public void setAddresstype(String addresstype) {
		this.addresstype = addresstype;
	}
	
	
}

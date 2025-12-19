package com.alpha.Easybuy.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Product {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
private int id ;
private String productname;
private int pquantity;
private String catagory;
private double priceperunit;
private String brandname;
private String pdesription;
private String availabilitystatus = "avaliable";
public Product() {
	super();
}
public Product( String productname, int pquantity, String catagory, double priceperunit, String brandname,
		String pdesription, String availabilitystatus) {
	super();

	this.productname = productname;
	this.pquantity = pquantity;
	this.catagory = catagory;
	this.priceperunit = priceperunit;
	this.brandname = brandname;
	this.pdesription = pdesription;
	this.availabilitystatus = availabilitystatus;
}
public int getId() {
	return id;
}
public void setId(int id) {
	this.id = id;
}
public String getProductname() {
	return productname;
}
public void setProductname(String productname) {
	this.productname = productname;
}
public int getPquantity() {
	return pquantity;
}
public void setPquantity(int pquantity) {
	this.pquantity = pquantity;
}
public String getCatagory() {
	return catagory;
}
public void setCatagory(String catagory) {
	this.catagory = catagory;
}
public double getPriceperunit() {
	return priceperunit;
}
public void setPriceperunit(double priceperunit) {
	this.priceperunit = priceperunit;
}
public String getBrandname() {
	return brandname;
}
public void setBrandname(String brandname) {
	this.brandname = brandname;
}
public String getPdesription() {
	return pdesription;
}
public void setPdesription(String pdesription) {
	this.pdesription = pdesription;
}
public String getAvailabilitystatus() {
	return availabilitystatus;
}
public void setAvailabilitystatus(String availabilitystatus) {
	this.availabilitystatus = availabilitystatus;
}

}

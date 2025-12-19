package com.alpha.Easybuy.Dto;

public class productdto {

	
	private String name ;
	private int pquantity ;
	private String  catagory ;
	private double priceperunit;
	
	private String brandname;
	private String desription;
	public productdto(String name, int pquantity, String catagory, double priceperunit, String brandname,
			String desription) {
		super();
		this.name = name;
		this.pquantity = pquantity;
		this.catagory = catagory;
		this.priceperunit = priceperunit;
		this.brandname = brandname;
		this.desription = desription;
	}
	public productdto() {
		super();
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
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
	public String getDesription() {
		return desription;
	}
	public void setDesription(String desription) {
		this.desription = desription;
	}
	
	
	
	
	
	
	
	
}

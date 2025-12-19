package com.alpha.Easybuy.Entity;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "orders")
public class Order {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
private int id ;
private  String oderstatus = "pending";
private String date;
private String pickup;
private String drouploc;
private String expecteddate;
private double price;
@OneToMany(cascade=CascadeType.ALL)

private List<Product> plist ;
@ManyToOne(cascade=CascadeType.ALL)
private Customer customer;
@ManyToOne(cascade=CascadeType.ALL)
private  Carrier carrer ;
public Order() {
	super();
}
public Order( String oderstatus, String date, String pickup, String drouploc, String expecteddate, double price,
		List<Product> plist, Customer customer, Carrier carrer) {
	super();
	
	this.oderstatus = oderstatus;
	this.date = date;
	this.pickup = pickup;
	this.drouploc = drouploc;
	this.expecteddate = expecteddate;
	this.price = price;
	this.plist = plist;
	this.customer = customer;
	this.carrer = carrer;
}
public int getId() {
	return id;
}
public void setId(int id) {
	this.id = id;
}
public String getOderstatus() {
	return oderstatus;
}
public void setOderstatus(String oderstatus) {
	this.oderstatus = oderstatus;
}
public String getDate() {
	return date;
}
public void setDate(String date) {
	this.date = date;
}
public String getPickup() {
	return pickup;
}
public void setPickup(String pickup) {
	this.pickup = pickup;
}
public String getDrouploc() {
	return drouploc;
}
public void setDrouploc(String drouploc) {
	this.drouploc = drouploc;
}
public String getExpecteddate() {
	return expecteddate;
}
public void setExpecteddate(String expecteddate) {
	this.expecteddate = expecteddate;
}
public double getPrice() {
	return price;
}
public void setPrice(double price) {
	this.price = price;
}
public List<Product> getPlist() {
	return plist;
}
public void setPlist(List<Product> plist) {
	this.plist = plist;
}
public Customer getCustomer() {
	return customer;
}
public void setCustomer(Customer customer) {
	this.customer = customer;
}
public Carrier getCarrer() {
	return carrer;
}
public void setCarrer(Carrier carrer) {
	this.carrer = carrer;
}


}

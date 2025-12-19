package com.alpha.Easybuy.Entity;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class Carrier {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
private int id ;
private String carriername;
private long carriemobnum;
private String email;
private int capacity;
@OneToMany(cascade=CascadeType.ALL)
private List<Order> olist;
public Carrier() {
	super();
}
public Carrier( String carriername, long carriemobnum, String email, int capacity, List<Order> olist) {
	super();
	
	this.carriername = carriername;
	this.carriemobnum = carriemobnum;
	this.email = email;
	this.capacity = capacity;
	this.olist = olist;
}
public int getId() {
	return id;
}
public void setId(int id) {
	this.id = id;
}
public String getCarriername() {
	return carriername;
}
public void setCarriername(String carriername) {
	this.carriername = carriername;
}
public long getCarriemobnum() {
	return carriemobnum;
}
public void setCarriemobnum(long carriemobnum) {
	this.carriemobnum = carriemobnum;
}
public String getEmail() {
	return email;
}
public void setEmail(String email) {
	this.email = email;
}
public int getCapacity() {
	return capacity;
}
public void setCapacity(int capacity) {
	this.capacity = capacity;
}
public List<Order> getOlist() {
	return olist;
}
public void setOlist(List<Order> olist) {
	this.olist = olist;
}

}

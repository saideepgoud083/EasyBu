package com.alpha.Easybuy.Entity;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;

@Entity
public class Customer {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
private int id ;
private String name;
private long mobnum;
private String Email;

@OneToMany(cascade = CascadeType.ALL)

private List<Address> addreslist ;
@OneToMany(cascade = CascadeType.ALL)
private List<Order> listoder;
@ManyToMany(cascade = CascadeType.ALL)
private List<Product> cart ;

public Customer() {
	super();
}

public Customer( String name, long mobnum, String email, List<Address> addreslist, List<Order> listoder,
		List<Product> cart) {
	super();
	
	this.name = name;
	this.mobnum = mobnum;
	Email = email;
	this.addreslist = addreslist;
	this.listoder = listoder;
	this.cart = cart;
}

public int getId() {
	return id;
}

public void setId(int id) {
	this.id = id;
}

public String getName() {
	return name;
}

public void setName(String name) {
	this.name = name;
}

public long getMobnum() {
	return mobnum;
}

public void setMobnum(long mobnum) {
	this.mobnum = mobnum;
}

public String getEmail() {
	return Email;
}

public void setEmail(String email) {
	Email = email;
}

public List<Address> getAddreslist() {
	return addreslist;
}

public void setAddreslist(List<Address> addreslist) {
	this.addreslist = addreslist;
}

public List<Order> getListoder() {
	return listoder;
}

public void setListoder(List<Order> listoder) {
	this.listoder = listoder;
}

public List<Product> getCart() {
	return cart;
}

public void setCart(List<Product> cart) {
	this.cart = cart;
}


}

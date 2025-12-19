package com.alpha.Easybuy.Entity;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class Admin {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)

	private int id ;
	private String name ;
	private long mobnum;
	private String email;
	@OneToMany(cascade=CascadeType.ALL)
	private List<Address> addresslist ;
	
	public Admin() {
		super();
	}
	public Admin( String name, long mobnum, String email, List<Address> addresslist) {
		super();
		
		this.name = name;
		this.mobnum = mobnum;
		this.email = email;
		this.addresslist = addresslist;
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
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public List<Address> getAddresslist() {
		return addresslist;
	}
	public void setAddresslist(List<Address> addresslist) {
		this.addresslist = addresslist;
	}
	

}

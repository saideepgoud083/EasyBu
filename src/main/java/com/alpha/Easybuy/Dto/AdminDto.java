package com.alpha.Easybuy.Dto;

public class AdminDto {

	private String name;
	 
	private long mobnum ;
	
	private String email ;

	public AdminDto() {
		super();
	}

	public AdminDto(String name, long mobnum, String email) {
		super();
		this.name = name;
		this.mobnum = mobnum;
		this.email = email;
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
	
	
	
}

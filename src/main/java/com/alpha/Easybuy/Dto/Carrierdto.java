package com.alpha.Easybuy.Dto;

public class Carrierdto {

	private String name ;
	private  long mobnum;
	private String mailid;
	public Carrierdto() {
		super();
	}
	public Carrierdto(String name, long mobnum, String mailid) {
		super();
		this.name = name;
		this.mobnum = mobnum;
		this.mailid = mailid;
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
	public String getMailid() {
		return mailid;
	}
	public void setMailid(String mailid) {
		this.mailid = mailid;
	}
	
	
	
	
	
	
	
}

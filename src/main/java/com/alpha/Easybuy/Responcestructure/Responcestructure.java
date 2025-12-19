package com.alpha.Easybuy.Responcestructure;

public class Responcestructure<T> {


	
	
	private int statuescode ;
	
	private String massage ;
	
	private T data ;

	public Responcestructure() {
		super();
	}

	public Responcestructure(int statuescode, String massage, T data) {
		super();
		this.statuescode = statuescode;
		this.massage = massage;
		this.data = data;
	}

	public int getStatuescode() {
		return statuescode;
	}

	public void setStatuescode(int statuescode) {
		this.statuescode = statuescode;
	}

	public String getMassage() {
		return massage;
	}

	public void setMassage(String massage) {
		this.massage = massage;
	}

	public T getData() {
		return data;
	}

	public void setData(T data) {
		this.data = data;
	}

	@Override
	public String toString() {
		return "Responcestructure [statuescode=" + statuescode + ", massage=" + massage + ", data=" + data + "]";
	}
	
	

}

package org.productsys;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
@Component("car")
public class Car {
	
	private String model;
	private String cname;
	private int year;
	private Engine e;
	private Tyre t;
	private Battery b;
	/*
	Car(Engine e,Tyre t,Battery b)
	{
		this.e=e;
		this.t=t;
		this.b=b;
	}*/
	
	@Autowired
	public void setEngine(Engine e) {
		this.e = e;
	}
	
	@Autowired
	public void setTyre(Tyre t) {
		this.t = t;
	}
	
	@Autowired
	public void setBattery(Battery b) {
		this.b = b;
	}
	
	//@Autowired
	public String getModel() {
		return model;
	}
	@Value("Swift")
	public void setModel(String model) {
		this.model = model;
	}
	public String getCname() {
		return cname;
	}
	@Value("Maruti Suzuki")
	public void setCname(String cname) {
		this.cname = cname;
	}
	public int getYear() {
		return year;
	}
	@Value("2026")
	public void setYear(int year) {
		this.year = year;
	}
	
	public void cardisplay() {
		System.out.println("Car details ");
		System.out.println("Car model :"+model);
		System.out.println("Company name :"+cname);
		System.out.println("manufacturing year :"+year);
		System.out.println("Engine details");
		e.enginedisplay();
		System.out.println("Tyre details");
		t.tyredisplay();
		System.out.println("Battery details");
		b.batterydisplay();
		
	}
	

}

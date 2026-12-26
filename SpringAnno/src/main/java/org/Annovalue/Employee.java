package org.Annovalue;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component("e")
@Scope("prototype")
public class Employee {

	
	private int id;
	
	private String name;
	public int getId() {
		return id;
	}
	@Value("1")
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	@Value("RAM")
	public void setName(String name) {
		this.name = name;
	}
	public int getSal() {
		return sal;
	}
	@Value("1000")
	public void setSal(int sal) {
		this.sal = sal;
	}
	
	private int sal;
	public Employee()
	{
		System.out.println("I am Constructor");
	}
	/*
	public void show() {
		System.out.println("id "+id);
		System.out.println("Name "+name);
		System.out.println("Sal "+sal);
	}*/
	
}

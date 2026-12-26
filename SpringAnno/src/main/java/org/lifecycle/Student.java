package org.lifecycle;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

@Component("s")
public class Student  {  //InitializingBean,DisposableBean 

	private int id;
	private String name;
	private float per;
	public int getId() {
		return id;
	}
	public Student()
	{
		System.out.println("I am constructor");
	}
	@Value("1")
	public void setId(int id) {
		System.out.println("Dependency injection");
		this.id = id;
	}
	public String getName() {
		return name;
	}
	@Value("Ram")
	public void setName(String name) {
		this.name = name;
	}
	public float getPer() {
		return per;
	}
	@Value("54.3")
	public void setPer(float per) {
		this.per = per;
	}
	
	public void myutil()
	{
		System.out.println("I am utility");
	}
	
	@PostConstruct
	public void initMethod()
	{
		System.out.println("I am init method");
	}
	@PreDestroy
	public void destroyMethod()
	{
		System.out.println("I am destroy method");
	}
	
	/*
	@Override
	public void destroy() throws Exception {
		// TODO Auto-generated method stub
		System.out.println("I am destroy method");
	}
	@Override
	public void afterPropertiesSet() throws Exception {
		// TODO Auto-generated method stub
		System.out.println("I am init method");
	}*/
}

package org.model;

public class Student {
	private int id;
	private String name;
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
	public int getPer() {
		return per;
	}
	public void setPer(int per) {
		this.per = per;
	}
	private int per;
	
	public Student() {
		// TODO Auto-generated constructor stub
	}
	public Student(int id,String name,int per)
	{
		this.id=id;
		this.name=name;
		this.per=per;
	}

}

/*Assignment 1: Student Management System
Problem Statement:
Develop a Student Management System using a single POJO class named Student.
Description:
Create a Student class with the following properties:
1. Student ID
2. Student Name
3. Course Name
4. Email Address
5. Mobile Number
Requirements:
Create private data members for all properties.
Provide setter methods for each property.
Provide a display method to display student information.
Create an object of the Student class.
Inject all property values using setter methods.
Display the complete student details.
Expected Output:

Student ID: 101
Student Name: Rahul Patil
Course Name: Java Full Stack
Email: rahul@gmail.com
Mobile: 9876543210
*/
package org.springcore;

public class Student1 {
	private int id;
	private String name;
	private String cname;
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
	public String getCname() {
		return cname;
	}
	public void setCname(String cname) {
		this.cname = cname;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public long getMobno() {
		return mobno;
	}
	public void setMobno(long mobno) {
		this.mobno = mobno;
	}
	private String email;
	private long mobno;
	
	public void display()
	{
		System.out.println("id: "+id);
		System.out.println("Name: "+name);
		System.out.println("Course Name: "+cname);
		System.out.println("Email: "+email);
		System.out.println("Mobile No: "+mobno);
		
		
	}

}

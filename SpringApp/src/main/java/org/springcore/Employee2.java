/*Assignment 2: Employee Management System
Problem Statement:  Develop an Employee Management System using a single POJO class named Employee.
Description:
Create an Employee class with the following properties:
1. Employee ID
2. Employee Name
3. Department
4. Designation
5. Salary

Requirements:
Declare all variables as private.
Create setter methods for injecting values.
Create a method to display employee information.
Create an object of the Employee class.
Inject employee details using setter methods only.
Display all employee information.

Expected Output:
Employee ID: 501
Employee Name: Amit Sharma
Department: IT
Designation: Software Developer
Salary: 45000
*/
package org.springcore;

public class Employee2 {
	private int eid;
	private String ename;
	private String dept;
	private String design;
	private int sal;
	public int getEid() {
		return eid;
	}
	public void setEid(int eid) {
		this.eid = eid;
	}
	public String getEname() {
		return ename;
	}
	public void setEname(String ename) {
		this.ename = ename;
	}
	public String getDept() {
		return dept;
	}
	public void setDept(String dept) {
		this.dept = dept;
	}
	public String getDesign() {
		return design;
	}
	public void setDesign(String design) {
		this.design = design;
	}
	public int getSal() {
		return sal;
	}
	public void setSal(int sal) {
		this.sal = sal;
	}
	public void display()
	{
		System.out.println("eid: "+eid);
		System.out.println("eName: "+ename);
		System.out.println("Department: "+dept);
		System.out.println("Designation: "+design);
		System.out.println("Salary: "+sal);
	}

}

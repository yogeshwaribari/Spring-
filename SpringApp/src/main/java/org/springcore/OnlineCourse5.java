/*Assignment 5: Online Course Management System
Problem Statement: Develop an Online Course Management System using a single POJO class named Course.
Description:
Create a Course class with the following properties:
1. Course ID
2. Course Name
3. Trainer Name
4. Course Duration (Months)
5. Course Fees

Requirements:
Declare all variables as private.
Create setter methods for injecting course details.
Create a method to display complete course information.
Create a method to calculate the course fee after applying a 10% discount.
Create an object of the Course class.
Inject all values using setter methods only.

Display course details and discounted fees.

Expected Output:
Course ID: 301
Course Name: Java Full Stack
Trainer Name: Giri Sir
Course Duration: 6 Months
Course Fees: 30000
Discount: 10%
Final Course Fees: 27000

*/
package org.springcore;

public class OnlineCourse5 {
	private int id;
	private String cname;
	private String trainername;
	private String cduration;
	private int fees;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getCname() {
		return cname;
	}
	public void setCname(String cname) {
		this.cname = cname;
	}
	public String getTrainername() {
		return trainername;
	}
	public void setTrainername(String trainername) {
		this.trainername = trainername;
	}
	public String getCduration() {
		return cduration;
	}
	public void setCduration(String cduration) {
		this.cduration = cduration;
	}
	public int getFees() {
		return fees;
	}
	public void setFees(int fees) {
		this.fees = fees;
	}
	public void discount() {
		// TODO Auto-generated method stub
		System.out.println("Course id :"+id);
		System.out.println("Course name :"+cname);
		System.out.println("Trainer Name: :"+trainername);
		System.out.println("Duration :"+cduration);
		System.out.println("Fees :"+fees);
		System.out.println("Discount :10%");
		int d=(fees*10)/100;
		System.out.println("Final Course Fees :"+(fees-d));
	}
	
}

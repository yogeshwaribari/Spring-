/*Assignment 3: Product Management System
Problem Statement: Develop a Product Management System using a single POJO class named Product.
Description:
Create a Product class with the following properties:
1. Product ID
2. Product Name
3. Brand Name
4. Product Price
5. Quantity


Requirements:
Create private data members.
Implement setter methods for all properties.
Create a method to calculate and display the total product value (Price × Quantity).
Create an object of the Product class.
Inject product information using setter methods.
Display product details and total product value.

Expected Output:
Product ID: 201
Product Name: Laptop
Brand Name: Dell
Product Price: 55000
Quantity: 2
Total Product Value: 110000
*/
package org.springcore;

public class Product3 {
	private int id;
	private String name;
	private String bname;
	private int price;
	private int qty;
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
	public String getBname() {
		return bname;
	}
	public void setBname(String bname) {
		this.bname = bname;
	}
	public int getPrice() {
		return price;
	}
	public void setPrice(int price) {
		this.price = price;
	}
	public int getQty() {
		return qty;
	}
	public void setQty(int qty) {
		this.qty = qty;
	}
	
	public void cal() {
		// TODO Auto-generated method stub
		System.out.println("Product id :"+id);
		System.out.println("Product name :"+name);
		System.out.println("Brand name :"+bname);
		System.out.println("price :"+price);
		System.out.println("Quantity :"+qty);
		System.out.println("Total product value :"+(price*qty));
	}

}

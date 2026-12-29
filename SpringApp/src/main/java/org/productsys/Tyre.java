package org.productsys;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
@Component("t")
public class Tyre {

	private String brand;
	private String size;
	public String getBrand() {
		return brand;
	}
	@Value("MRF")
	public void setBrand(String brand) {
		this.brand = brand;
	}
	public String getSize() {
		return size;
	}
	@Value("195/65 R15")
	public void setSize(String size) {
		this.size = size;
	}
	public int getQuantity() {
		return quantity;
	}
	@Value("4")
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	private int quantity;
	
	
	public void tyredisplay()
	{
		System.out.println("Tyer brand :"+brand);
		System.out.println("Tyer Size :"+size);
		System.out.println("Tyer quantity :"+quantity);
	}
}

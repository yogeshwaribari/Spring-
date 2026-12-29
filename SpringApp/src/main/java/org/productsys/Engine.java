/*3. Manufacturing Domain – Product Assembly System 
Scenario:
An automobile manufacturing company manufactures cars using different components such
as engines, tyres, batteries, and seats.
The Car class requires objects of the Engine, Tyre, and Battery classes to represent the
components required to manufacture a car.
Requirements:
1. Create an Engine class to maintain engine details such as engine number, engine type, and
engine capacity.
2. Create a Tyre class to maintain tyre details such as tyre brand, tyre size, and quantity.
3. Create a Battery class to maintain battery details such as battery brand, voltage, and
capacity.
4. Create a Car class to maintain car details such as car model, company name, and
manufacturing year.
5. The Car class must depend on Engine, Tyre, and Battery classes.
6. Provide the required component objects while creating a car object.
7. Display complete car details along with engine, tyre, and battery information.
8. Verify that all required components are available before completing car assembly.
9. Display the final car assembly status.
Object Dependency: Car depends on Engine, Tyre, and Battery.
*/
package org.productsys;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component("e")
public class Engine {
	
	
	private int enumber;
	public int getEnumber() {
		return enumber;
	}
	@Value("101")
	public void setEnumber(int enumber) {
		this.enumber = enumber;
	}
	public String getEtype() {
		return etype;
	}
	@Value("petrol")
	public void setEtype(String etype) {
		this.etype = etype;
	}
	public int getEcapacity() {
		return ecapacity;
	}
	@Value("1000")
	public void setEcapacity(int ecapacity) {
		this.ecapacity = ecapacity;
	}
	private String etype;
	private int ecapacity;
	
	public void enginedisplay()
	{
		System.out.println("Engine Number :"+enumber);
		System.out.println("Engine Type :"+etype);
		System.out.println("Engine Capacity :"+ecapacity);
	}
	

}

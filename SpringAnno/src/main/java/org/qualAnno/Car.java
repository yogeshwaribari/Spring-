package org.qualAnno;

import org.springframework.stereotype.Component;

@Component("car")
public class Car implements Vehicle {

	@Override
	public void engine() {
		System.out.println("I am Car");
		
	}

}

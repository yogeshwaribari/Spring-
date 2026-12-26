package org.qualAnno;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component("b")
@Primary
public class Bike implements Vehicle{

	@Override
	public void engine() {
		System.out.println("I am bike");
		
	}

}

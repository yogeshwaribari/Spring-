package org.productsys;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Mainclass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		AnnotationConfigApplicationContext a=new AnnotationConfigApplicationContext(Testconfig.class);
		Car c=(Car)a.getBean("car");
		c.cardisplay();
		a.close();
	}

}

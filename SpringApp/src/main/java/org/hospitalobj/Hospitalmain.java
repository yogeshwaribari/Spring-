package org.hospitalobj;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Hospitalmain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ClassPathXmlApplicationContext c=new ClassPathXmlApplicationContext("hospital.xml");
		Appointment ap=(Appointment)c.getBean("a");
		ap.show();
	}

}

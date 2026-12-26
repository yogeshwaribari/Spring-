package org.clientApp;

import org.example.TestConfig;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import Assignment1.InsuranceController;

public class Assignment1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		AnnotationConfigApplicationContext c=new AnnotationConfigApplicationContext(TestConfig.class);
		InsuranceController i=(InsuranceController)c.getBean("con");
		i.show();
	}

}

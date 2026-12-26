package org.clientApp;

import org.Annovalue.Employee;
import org.example.TestConfig;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class ValueApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		AnnotationConfigApplicationContext a =new AnnotationConfigApplicationContext(TestConfig.class);
		Employee e=(Employee)a.getBean("e");
		//e.show();
		
	}

}

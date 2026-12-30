package org.clientApp;

import org.Annovalue.Employee;

import org.example.TestConfig;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class ScopeAnno {

	public static void main(String[] args) {
		AnnotationConfigApplicationContext c=new AnnotationConfigApplicationContext(TestConfig.class);
		Employee e1=(Employee)c.getBean("e");
		Employee e2=(Employee)c.getBean("e");
		
		
		Employee e3=(Employee)c.getBean("e");
		
	}

}
  
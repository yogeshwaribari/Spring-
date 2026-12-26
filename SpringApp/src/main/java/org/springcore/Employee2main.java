package org.springcore;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Employee2main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ClassPathXmlApplicationContext c=new ClassPathXmlApplicationContext("testdata.xml");
		Object obj=c.getBean("emp");
		Employee2 emp=(Employee2)obj;
		emp.display();

	}

}

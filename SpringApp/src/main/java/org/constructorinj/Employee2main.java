package org.constructorinj;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Employee2main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ClassPathXmlApplicationContext c=new ClassPathXmlApplicationContext("Emp2const.xml");
		Employee2 e=(Employee2)c.getBean("emp");
		e.display();
	}

}

package org.springcore;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Empmain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ClassPathXmlApplicationContext c= new ClassPathXmlApplicationContext("testdata.xml");
		
		Employee emp=(Employee)c.getBean("e");
		emp.show();

	}

}

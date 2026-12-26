package org.springcore;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Student1main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ClassPathXmlApplicationContext c=new ClassPathXmlApplicationContext("testdata.xml");
		
		Student1 st=(Student1)c.getBean("s");
		st.display();

	}

}

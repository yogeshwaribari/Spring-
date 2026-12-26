package org.springcore;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class OnlineCourse5main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ClassPathXmlApplicationContext c=new ClassPathXmlApplicationContext("testdata.xml");
		Object obj=c.getBean("oc");
		OnlineCourse5 oc=(OnlineCourse5)obj;
		oc.discount();

	}

}

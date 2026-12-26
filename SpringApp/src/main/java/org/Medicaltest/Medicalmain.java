package org.Medicaltest;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Medicalmain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ClassPathXmlApplicationContext c=new ClassPathXmlApplicationContext("Medical.xml");
		MedicalTest m=(MedicalTest)c.getBean("mt");
		m.mdisplay();
	}

}

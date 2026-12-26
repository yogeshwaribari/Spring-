package org.clientApp;

import org.example.TestConfig;
import org.qualAnno.ManuFact;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class QualiAnno {

	public static void main(String[] args) {
		AnnotationConfigApplicationContext a=new AnnotationConfigApplicationContext(TestConfig.class);
		ManuFact m=(ManuFact)a.getBean("m");
		m.show();
	}

}

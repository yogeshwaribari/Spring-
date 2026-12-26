package org.clientApp;

import org.Annovalue.Company;
import org.example.TestConfig;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Autowired {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		AnnotationConfigApplicationContext c =new AnnotationConfigApplicationContext(TestConfig.class);
		Company com=(Company)c.getBean("com");
		com.show();
	}

}

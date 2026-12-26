package org.clientApp;

import org.example.TestConfig;
import org.lifecycle.Student;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class TestLifecycle {

	public static void main(String[] args) {
		AnnotationConfigApplicationContext context=new AnnotationConfigApplicationContext(TestConfig.class);
		Student s1=(Student)context.getBean("s");
		s1.myutil();
		context.close();

	}

}

package Assignment5;

import org.example.TestConfig;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Doctermain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		AnnotationConfigApplicationContext a=new AnnotationConfigApplicationContext(TestConfig.class);
		DocterService d=(DocterService)a.getBean("ds");
		d.doctordetails();

		a.close();
	}

}

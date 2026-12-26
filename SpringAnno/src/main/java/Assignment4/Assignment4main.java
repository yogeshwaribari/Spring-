package Assignment4;

import java.lang.reflect.AnnotatedArrayType;

import org.example.TestConfig;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Assignment4main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		AnnotationConfigApplicationContext a =new AnnotationConfigApplicationContext(TestConfig.class);
		Productioncontrol pc=(Productioncontrol)a.getBean("proc");
		pc.show();

	}

}

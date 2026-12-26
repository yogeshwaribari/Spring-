package Assignment3;

import org.example.TestConfig;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Assignment3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		AnnotationConfigApplicationContext a=new AnnotationConfigApplicationContext(TestConfig.class);
		PaymentControl ps=(PaymentControl)a.getBean("pc");
		ps.show();
	}

}

package Assignment6;

import org.example.TestConfig;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Roommain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		AnnotationConfigApplicationContext a=new AnnotationConfigApplicationContext(TestConfig.class);
		RoomBookingService rbs=(RoomBookingService)a.getBean("rb");
		rbs.bookroom();
		a.close();
	}

}

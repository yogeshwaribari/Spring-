package Assignment3;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component("upi")
@Primary
public class UPIPayment implements PaymentService{

	public void pay() {
		System.out.println("payment using UPI");
		
	}

}

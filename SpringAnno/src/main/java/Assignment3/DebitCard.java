package Assignment3;

import org.springframework.stereotype.Component;

@Component("dc")
public class DebitCard implements PaymentService{

	@Override
	public void pay() {
		System.out.println("Payment using Debitcard");
		
	}

}

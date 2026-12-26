package Assignment3;

import org.springframework.stereotype.Component;

@Component("net")
public class NetBanking implements PaymentService{

	@Override
	public void pay() {
		System.out.println("Payment using NetBanking");
		
	}

}

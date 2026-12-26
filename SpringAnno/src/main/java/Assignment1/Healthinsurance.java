package Assignment1;

import org.springframework.stereotype.Component;

@Component("health")
public class Healthinsurance implements Insurance {

	@Override
	public void showPolicyDetails() {
		System.out.println("Health Insurance Details");
		
	}

}

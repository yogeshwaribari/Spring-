package Assignment1;

import org.springframework.stereotype.Component;

@Component("vehicle")
public class Vehicleinsurance implements Insurance{

	@Override
	public void showPolicyDetails() {
		System.out.println("Vehicle insurance Details");
		
	}

	
}

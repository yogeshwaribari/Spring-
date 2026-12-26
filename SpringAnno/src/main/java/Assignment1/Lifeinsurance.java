package Assignment1;

import org.springframework.stereotype.Component;

@Component("life")
public class Lifeinsurance implements Insurance {

	@Override
	public void showPolicyDetails() {

System.out.println("LifeInsurance Plan");
		
	}

	
}

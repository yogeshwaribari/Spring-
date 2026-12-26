package Assignment4;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component("ele")

public class ElectronicProduction implements Production{

	@Override
	public void product() {
		// TODO Auto-generated method stub
		System.out.println("Electronics products");
	}

}

package Assignment4;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component("auto")
@Primary
public class AutomobileProduction implements Production{

	@Override
	public void product() {
		System.out.println("AutoMobile Product");
		
	}

}

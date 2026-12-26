package Assignment2;

import org.springframework.stereotype.Component;

@Component("off")
public class Offline implements TeachingService{

	@Override
	public void mode() {
		System.out.println("Teaching offline mode");
		
	}

}

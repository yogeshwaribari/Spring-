package Assignment2;

import org.springframework.stereotype.Component;

@Component("hy")
public class Hybrid implements TeachingService{

	@Override
	public void mode() {
		System.out.println("Teaching hybrid mode");
		
	}

}

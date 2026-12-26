package Assignment2;

import org.springframework.stereotype.Component;

@Component("on")
public class Online implements TeachingService{

	@Override
	public void mode() {
		// TODO Auto-generated method stub
		System.out.println("Teaching Online mode");
	}

	
}

package Assignment2;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component("sc")
public class StudentController {

	@Autowired
	@Qualifier("hy")
	TeachingService ts;
	
	public void set(TeachingService ts)
	{
		this.ts=ts;
	}
	
	public void show()
	{
		ts.mode();
	}
	
}

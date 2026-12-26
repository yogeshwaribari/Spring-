package Assignment4;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component("proc")
public class Productioncontrol {

	@Autowired
	Production p;
	public void show()
	{
		p.product();
	}
	
}

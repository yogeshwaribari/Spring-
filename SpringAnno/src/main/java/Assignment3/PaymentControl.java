package Assignment3;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component("pc")
public class PaymentControl {

	@Autowired
	PaymentService ps;
	
	public void set(PaymentService ps)
	{
		this.ps=ps;
	}
	public void show()
	{
		ps.pay();
	}
}

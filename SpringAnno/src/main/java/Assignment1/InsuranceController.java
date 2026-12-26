package Assignment1;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component("con")
public class InsuranceController {

	@Autowired
	@Qualifier("life")
	Insurance inst;
	public void setInsurance(Insurance inst)
	{
		this.inst=inst;
	}
	public void show()
	{
		inst.showPolicyDetails();
	}
}

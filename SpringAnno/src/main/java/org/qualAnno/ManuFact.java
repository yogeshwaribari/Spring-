
 package org.qualAnno;
 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
@Component("m")
public class ManuFact {
	@Autowired
	//@Qualifier("b")
	Vehicle v;
	public void setvehicle(Vehicle v)
	{
		this.v=v;
	}
	public void show()
	{
		v.engine();
	}
	

}
 
 
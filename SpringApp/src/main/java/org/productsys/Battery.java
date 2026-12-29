
package org.productsys;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
@Component("b")
public class Battery {

	private String bbrand;
	private int voltage;
	public String getBbrand() {
		return bbrand;
	}
	@Value("Exide")
	public void setBbrand(String bbrand) {
		this.bbrand = bbrand;
	}
	public int getVoltage() {
		return voltage;
	}
	@Value("12")
	public void setVoltage(int voltage) {
		this.voltage = voltage;
	}
	public int getBcap() {
		return bcap;
	}
	@Value("60")
	public void setBcap(int bcap) {
		this.bcap = bcap;
	}
	private int bcap;
	
	public void batterydisplay()
	{
		System.out.println("Battery brand :"+bbrand);
		System.out.println("Battery voltage :"+voltage);
		System.out.println("Battery Capacity :"+bcap);
	}
	
}

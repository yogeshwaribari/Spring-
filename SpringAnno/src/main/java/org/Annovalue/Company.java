package org.Annovalue;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component("com")
public class Company {
@Autowired
	private Employee e;

	public Employee getE() {
		return e;
	}

	public void setE(Employee e) {
		this.e = e;
	}
	public void show() {
		System.out.println("id "+e.getId());
		System.out.println("Name "+e.getName());
		System.out.println("Sal "+e.getSal());
	}
}

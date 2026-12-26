package org.JDBC.obj;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import org.springframework.jdbc.core.PreparedStatementSetter;

public class Employee implements PreparedStatementSetter {
	private String name;
	private int sal;
	private int id;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public Employee() {
		// TODO Auto-generated constructor stub
	}
	Employee(String name,int sal)
	{
		this.name=name;
		this.sal=sal;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getSal() {
		return sal;
	}
	public void setSal(int sal) {
		this.sal = sal;
	}
	@Override
	public void setValues(PreparedStatement ps) throws SQLException {
		// TODO Auto-generated method stub
		ps.setInt(1, id);
		ps.setString(2,name);
		ps.setInt(3, sal);
		
	}
	
	
	

}

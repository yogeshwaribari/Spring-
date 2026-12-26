package org.JDBC.obj;

import org.springframework.jdbc.datasource.DriverManagerDataSource;

public class DataSourceOBJ {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		DriverManagerDataSource db=new DriverManagerDataSource();
		db.setDriverClassName("com.mysql.cj.jdbc.Driver");
		db.setUsername("root");
		db.setPassword("18102004");
		db.setUrl("jdbc:mysql://localhost:3306/march2026");
		if(db!=null)
		{
			System.out.println("Database is connected");
		}
		else
		{
			System.out.println("Database is not connected");
		}
	}

}

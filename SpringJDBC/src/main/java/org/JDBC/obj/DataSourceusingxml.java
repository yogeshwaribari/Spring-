package org.JDBC.obj;

import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

public class DataSourceusingxml {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ClassPathXmlApplicationContext c=new ClassPathXmlApplicationContext("Datasource.xml");
		DriverManagerDataSource db=(DriverManagerDataSource)c.getBean("datasource");
		if(db!=null)
		{
			System.out.println("Database is connected");
		}
		else
		{
			System.out.println("Database not connected");
		}
	}

}

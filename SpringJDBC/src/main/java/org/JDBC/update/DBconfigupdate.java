package org.JDBC.update;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

@Configuration
//@ComponentScan(basePackages = {"org.JDBC.update"})
public class DBconfigupdate {

	@Bean(name="dataSource")
	public DriverManagerDataSource getData()
	{
		DriverManagerDataSource db=new DriverManagerDataSource();
		db.setDriverClassName("com.mysql.cj.jdbc.Driver");
		db.setUsername("root");
		db.setPassword("18102004");
		db.setUrl("jdbc:mysql://localhost:3306/march2026");
		return db;
	}
	
	@Bean(name="template")
	public JdbcTemplate gettemp()
	{
//		DriverManagerDataSource d=this.getData();
//		JdbcTemplate t=new JdbcTemplate(d);
//		return t;
		
		return new JdbcTemplate(this.getData());
		
		
	}
}

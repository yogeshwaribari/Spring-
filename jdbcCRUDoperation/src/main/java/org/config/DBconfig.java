package org.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

@Configuration
@ComponentScan(basePackages = {"org.controller","org.model","org.repositry","org.service"})
public class DBconfig {

	@Bean(name="dataSource")
	public DriverManagerDataSource getdata()
	{
		DriverManagerDataSource db=new DriverManagerDataSource();
		db.setDriverClassName("com.mysql.cj.jdbc.Driver");
		db.setUsername("root");
		db.setPassword("18102004");
		db.setUrl("jdbc:mysql://localhost:3306/march2026");
		return db;
	}
	
	@Bean(name="template")
	public JdbcTemplate getjdbc()
	{
		return new JdbcTemplate(this.getdata());
	}
	
}

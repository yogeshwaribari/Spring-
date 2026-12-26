package org.JDBC.obj;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

@Configuration
@ComponentScan(basePackages = {"org.JDBC.obj"})
public class DBconfig {
	@Bean(name="dataSource")
	public DriverManagerDataSource getdata()
	{
		DriverManagerDataSource db=new DriverManagerDataSource();
		db.setUsername("root");
		db.setPassword("18102004");
		db.setDriverClassName("com.mysql.cj.jdbc.Driver");
		db.setUrl("jdbc:mysql://localhost:3306/march2026");
		return db;
		
	}
	
	@Bean("template")
	public JdbcTemplate getjdbc()
	{
		//DriverManagerDataSource d=this.getdata();
		//JdbcTemplate t=new JdbcTemplate(d);
		return new JdbcTemplate(this.getdata());
		
	}

}

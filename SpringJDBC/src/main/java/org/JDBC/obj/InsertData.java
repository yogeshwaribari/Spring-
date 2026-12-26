package org.JDBC.obj;

import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;

public class InsertData {

	public static void main(String[] args) {
		
		ClassPathXmlApplicationContext c=new ClassPathXmlApplicationContext("JDBCtemplate.xml");
		JdbcTemplate jt=(JdbcTemplate)c.getBean("template");
		jt.execute("insert into jdbc values('0','abc',10000)");
		System.out.println("record save");
	}

}

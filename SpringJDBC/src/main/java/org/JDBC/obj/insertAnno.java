package org.JDBC.obj;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.PreparedStatementSetter;

public class insertAnno {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner xyz=new Scanner(System.in);

		AnnotationConfigApplicationContext anno=new AnnotationConfigApplicationContext(DBconfig.class);
		JdbcTemplate temp=(JdbcTemplate)anno.getBean("template");
		System.out.println("Enter name and salary");
		String name=xyz.next();
		int sal=xyz.nextInt();
//		Employee e=new Employee();
//		e.setName(name);
//		e.setSal(sal);
		
//		PreparedStatementSetter p=new PreparedStatementSetter() {
//			
//			@Override
//			public void setValues(PreparedStatement ps) throws SQLException {
//				// TODO Auto-generated method stub
//				ps.setString(1, name);
//				ps.setInt(2, sal);
				
//			}
//		};
//	int val=temp.update("insert into jdbc values('0',?,?)" ,new Employee(name,sal));
		int val=temp.update("insert into jdbc values('0',?,?)" ,(PreparedStatement ps)->
		{
			ps.setString(1, name);
			ps.setInt(2, sal);
		});
	if(val>0)
	{
		System.out.println("record save");
	}
	else
	{
		System.out.println("record not save");
	}
		
	}

}

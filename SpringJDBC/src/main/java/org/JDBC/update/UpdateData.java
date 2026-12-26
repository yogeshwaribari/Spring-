package org.JDBC.update;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.PreparedStatementSetter;

public class UpdateData {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		AnnotationConfigApplicationContext a=new AnnotationConfigApplicationContext(DBconfigupdate.class);
		JdbcTemplate t=(JdbcTemplate)a.getBean("template");
		Scanner xyz=new Scanner(System.in);
		System.out.println("Enter id from update data");
		int id=xyz.nextInt();
		System.out.println("Enter new name");
		String name=xyz.next();
		System.out.println("Enter update sal");
		int sal=xyz.nextInt();
		
//		PreparedStatementSetter p=new PreparedStatementSetter() {
//			
//			@Override
//			public void setValues(PreparedStatement ps) throws SQLException {
//				// TODO Auto-generated method stub
//				ps.setString(1, name);
//				ps.setInt(2, sal);
//				ps.setInt(3, id);
//			}
//		};
//		int val=t.update("update jdbc set name=?,sal=? where id=?",p);
	int val=t.update("update jdbc set name=?,sal=? where id=?",(PreparedStatement ps)->
	{
		ps.setString(1, name);
		ps.setInt(2, sal);
		ps.setInt(3, id);
	});

		if(val>0)
		{
			System.out.println("update data");
		}
		else
		{
			System.out.println("Not updated");
		}
		
	}

}

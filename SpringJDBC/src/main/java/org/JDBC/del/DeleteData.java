package org.JDBC.del;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.PreparedStatementSetter;

public class DeleteData {

	public static void main(String[] args) {
		AnnotationConfigApplicationContext a=new AnnotationConfigApplicationContext(DBconfigdel.class);
		JdbcTemplate temp=(JdbcTemplate)a.getBean("template");
		
		Scanner xyz=new Scanner(System.in);
		System.out.println("Enter id from delete data");
		int id=xyz.nextInt();
//		PreparedStatementSetter p=new PreparedStatementSetter() {
//			
//			@Override
//			public void setValues(PreparedStatement ps) throws SQLException {
//				// TODO Auto-generated method stub
//				ps.setInt(1, id);
//			}
//		};
		int val=temp.update("delete from jdbc where id=?",(PreparedStatement ps)->
		{
			ps.setInt(1, id);
		});
		if(val>0)
		{
			System.out.println("Delete Data");
		}
		else
		{
			System.out.println("not delete data");
		}

	}

}

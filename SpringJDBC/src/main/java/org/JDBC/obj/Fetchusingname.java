package org.JDBC.obj;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.PreparedStatementSetter;
import org.springframework.jdbc.core.RowMapper;

public class Fetchusingname {
	public static void main(String[] args) {
	
		AnnotationConfigApplicationContext c=new AnnotationConfigApplicationContext(DBconfig.class);
		JdbcTemplate t=(JdbcTemplate)c.getBean("template");
		Scanner xyz=new Scanner(System.in);
		System.out.println("Enter name for search");
		String name=xyz.next();
		
//		List<Employee> list=t.query("select * from jdbc where name=?", new PreparedStatementSetter()
//				{
//
//					@Override
//					public void setValues(PreparedStatement ps) throws SQLException {
//						// TODO Auto-generated method stub
//						ps.setString(1, name);
//					}
//			
//				},new RowMapper<Employee>(){
//
//					@Override
//					public Employee mapRow(ResultSet rs, int rowNum) throws SQLException {
//						// TODO Auto-generated method stub
//						Employee e=new Employee();
//						e.setId(rs.getInt(1));
//						e.setName(rs.getString(2));
//						e.setSal(rs.getInt(3));
//						return e;
//					}
//				});
		List<Employee> list=t.query("select * from jdbc where name=?", (PreparedStatement ps)->ps.setString(1, name),
				(ResultSet rs, int rowNum)->
		{
			Employee e=new Employee();
			e.setId(rs.getInt(1));
			e.setName(rs.getString(2));
			e.setSal(rs.getInt(3));
			return e;
		
		}
		);
		list.forEach((e)->System.out.println(e.getId()+" "+e.getName()+" "+e.getSal()));
		
}
}

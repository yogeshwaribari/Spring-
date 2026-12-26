package org.JDBC.obj;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.*;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;

public class FetchData {

	public static void main(String[] args) {
		
	AnnotationConfigApplicationContext a=new AnnotationConfigApplicationContext(DBconfig.class);
	JdbcTemplate temp=(JdbcTemplate)a.getBean("template");
	
//	RowMapper<Employee> map=new RowMapper<Employee>() {
//		
//		@Override
//		public Employee mapRow(ResultSet rs, int rowNum) throws SQLException {
//			Employee e=new Employee();
//			e.setId(rs.getInt(1));
//			e.setName(rs.getString(2));
//			e.setSal(rs.getInt(3));
//			return e;
//		}
//	};
	List<Employee> list=temp.query("select * from jdbc",(ResultSet rs, int rowNum)->
	{
		Employee e=new Employee();
		e.setId(rs.getInt(1));
		e.setName(rs.getString(2));
		e.setSal(rs.getInt(3));
		
		
		return e;
	});	
	list.forEach((e)->System.out.println(e.getId()+" "+e.getName()+" "+e.getSal()));
	}

}

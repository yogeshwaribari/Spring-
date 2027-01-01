package org.repositry;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import org.model.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.PreparedStatementSetter;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
@Repository("studRepo")
public class StudentrepoImp implements Studentrepo {

	@Autowired
	JdbcTemplate template;
	@Override
	public boolean addstudent(Student model) {
		
		int value=template.update("insert into student values('0',?,?)",
				(PreparedStatement ps) ->{
						ps.setString(1, model.getName());
						ps.setInt(2, model.getPer());
					});
		return value>0?true:false;
	}

	@Override
	public List<Student> getAllstudent() {
		List<Student> liststud=template.query("select *from student",
				(ResultSet rs, int rowNum) -> new Student( 
						rs.getInt(1),
						rs.getString(2),
						rs.getInt(3))
						);
						return liststud;			
	}

	@Override
	public boolean delstudent(int id) {
		int value=template.update("delete from student where id=?",
			(PreparedStatement ps) -> {
						ps.setInt(1, id);
					});
		return value>0?true:false;
	}

	@Override
	public Student updatestudent(Student model) {
		int value=template.update("update student set name=?,per=? where id=?",
				(PreparedStatement ps) -> {
						ps.setString(1, model.getName());
						ps.setInt(2, model.getPer());
						ps.setInt(3, model.getId());
							
				});
				
		if (value>0)
			return model;
		else
			return null;
	}

}

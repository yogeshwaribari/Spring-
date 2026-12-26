package org.repositry;

import java.util.List;

import org.model.Student;

public interface Studentrepo {

	public boolean addstudent(Student model);
	public List<Student> getAllstudent();
	public boolean delstudent(int id);
	public Student updatestudent(Student model);
}

package org.service;

import java.util.List; 

import org.model.Student;

public interface Studentservice {

	public boolean addstudent(Student model);
	public List<Student> getAllstudent();
	public boolean delstudent(int id);
	public Student updatestudent(Student model);
	
}

package org.service;

import java.util.List;

import org.model.Student;
import org.repositry.Studentrepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
@Service("studService")
public class StudentServiceImp implements Studentservice{

	@Autowired
	Studentrepo studrepo;
	@Override
	public boolean addstudent(Student model) {
		// TODO Auto-generated method stub
		return studrepo.addstudent(model);
	}

	@Override
	public List<Student> getAllstudent() {
		// TODO Auto-generated method stub
		return studrepo.getAllstudent();
	}

	@Override
	public boolean delstudent(int id) {
		// TODO Auto-generated method stub
		return studrepo.delstudent(id);
	}

	@Override
	public Student updatestudent(Student model) {
		// TODO Auto-generated method stub
		return studrepo.updatestudent(model);
	}

}

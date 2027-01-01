package org.controller;

import java.util.List;
import java.util.Scanner;

import org.config.DBconfig;
import org.model.Student;
import org.repositry.Studentrepo;
import org.service.Studentservice;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class ClientApp {

	public static void main(String[] args) {

		AnnotationConfigApplicationContext a=new AnnotationConfigApplicationContext(DBconfig.class);
		Studentservice stud=(Studentservice)a.getBean("studService");
		
		do {
			Scanner xyz=new Scanner(System.in);
			System.out.println("1.Insert Student");
			System.out.println("2.Update Student");
			System.out.println("3.Delete Student");
			System.out.println("4.Display Student");
			System.out.println("5.Exit");
			System.out.println("Enter your choice");
			int ch=xyz.nextInt();
			
			switch(ch)
			{
			case 1:
				xyz.nextLine();
				System.out.println("Enter Name");
				String name=xyz.nextLine();
				System.out.println("Enter percentage");
				int per=xyz.nextInt();
				Student s1=new Student();
				s1.setName(name);
				s1.setPer(per);
				boolean res=stud.addstudent(s1);
				if(res)
				{
					System.out.println("Student Added.......");
				}
				else
				{
					System.out.println("Student not Added.....");
				}
				break;
				
			case 2:
				System.out.println("Enter id for update data");
				int uid=xyz.nextInt();
				xyz.nextLine();
				System.out.println("Enter name");
				String uname=xyz.nextLine();
				System.out.println("Enter Percentage");
				int uper=xyz.nextInt();
				Student sm=new Student();
				sm.setName(uname);
				sm.setPer(uper);
				sm.setId(uid);
				
				Student s=stud.updatestudent(sm);
				if(sm!=null)
				{
					System.out.println("record updated.......");
				}
				else
				{
					System.out.println("record not updated.....");
				}	
				break;
				
			case 3:
				System.out.println("Enter id from delete data");
				int did=xyz.nextInt();
				Boolean r=stud.delstudent(did);
				if(r)
				{
					System.out.println("Delete data successfully.....");
				}
				else
				{
					System.out.println("Not deleted data.....");
				}
				break;
				
			case 4:
				List<Student> o=stud.getAllstudent();
				if(o.isEmpty())
				{
					System.out.println("Data not found");
				}
				else
				{
					
					for(Student st:o)
					{
						System.out.println(st.getId()+"\t"+st.getName()+"\t"+st.getPer());
					}
 

				}
				break;
				
			case 5:
				System.exit(0);
				break;
				
				default:
					System.out.println("Wrong choice");
			}
			
			
		}while(true);
		
		
	}

}

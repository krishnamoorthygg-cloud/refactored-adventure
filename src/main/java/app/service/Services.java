package app.service;



import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Service;

import app.student.Student;



@Service
public class Services {
	
	private List<Student> list=new ArrayList<>();;
	public List<Student>getStudent()
	{
		
	list.add(new Student(101,"krishna","IT","chennai"));
	list.add(new Student(102,"moorthy","IT","chennai"));
	   return list;
	}
	
	public List<Student> getStudentDetails() {
		
		return getStudent();
	}



	public Student getStudentDetail(int student) {
		boolean status=true;
		for(int i=0;i<getStudent().size();i++)
		{
			if(getStudent().get(i).getId()==student)
			{
				status=false;
				return getStudent().get(i);
				
			}
			
		}
		
		return null;
		
	}
	 public boolean getAdd(Student student)
	 {
		 for(Student s:list)
		 {
			 if(s.getId()==student.getId())
               {
	            return false;
                }
		 }
		 list.add(student);
		 return true;
	 }

}


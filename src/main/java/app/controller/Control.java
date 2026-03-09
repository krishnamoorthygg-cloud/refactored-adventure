package app.controller;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import app.service.Services;
import app.student.Student;



@RestController
public class Control {
	
    @Autowired
	private Services service;
	
	@GetMapping("/student")
	public List<Student> getDetails()
	{
		return service.getStudentDetails();
	}
	
	@GetMapping("/st/{rno}")
	public Student getStudentDtatils(@PathVariable("rno")int st)
	{
		return service.getStudentDetail(st);
	}
	@PostMapping("/student")
	public boolean  getadd(@RequestBody Student st)
	{
		return service.getAdd(st);
	}
}


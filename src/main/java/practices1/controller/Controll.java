package practices1.controller;



import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

//import Service.Service1;

@RestController
public class Controll {

	//private Service1 service;
	@GetMapping("/Details")
	public String getStudent()
	{
		return "welcome";
	}
}

package com.example.SpringBoot;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
	@GetMapping("/hello")
     public String greet()
     {
    	 return"Hellow word";
     }
	@GetMapping("/about")
	public String aboutUs()
	{
		return "conquer victory";
	}
}

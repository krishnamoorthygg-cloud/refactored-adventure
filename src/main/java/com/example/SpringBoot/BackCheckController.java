package com.example.SpringBoot;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BackCheckController {
    
	
	@GetMapping("/welcome")
	public String welcome()
	{
		return "welcome Admin";
	}
}

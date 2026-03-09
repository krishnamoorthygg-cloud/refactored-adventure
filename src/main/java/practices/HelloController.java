package practices;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/Login")
public class HelloController {
   
	
	@GetMapping("/welcome")
	public String welcome()
	{
		return "welcome to SpringBoot";
	}
	
	@GetMapping("/add")
	public int add(@RequestParam  int a,@RequestParam  int b)
	{
		return a+b;
	}
}

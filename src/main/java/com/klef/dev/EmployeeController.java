package com.klef.dev;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EmployeeController {

	
	@GetMapping("/")
	public String home() {
		return "home";
	}
		

		@GetMapping("/demo")
		public String demo() {
			return "demo";
			
		
		
	}
}

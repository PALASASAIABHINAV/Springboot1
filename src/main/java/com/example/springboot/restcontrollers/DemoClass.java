package com.example.springboot.restcontrollers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DemoClass {
	@GetMapping("sum/{a}/{b}")
	public String demo8(@PathVariable int a,@PathVariable int b){
		return "Addition : "+(a+b);
	}
}

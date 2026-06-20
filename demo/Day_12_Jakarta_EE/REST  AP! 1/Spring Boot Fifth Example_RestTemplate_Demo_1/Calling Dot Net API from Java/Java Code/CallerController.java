package com.example.demo;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
public class CallerController 
{
	@Autowired
	private RestTemplate template;
	
	
	  @GetMapping("/getDetails") 
	  public List<?> getDetails() 
	  { 
		  System.out.println("Calling Dot Net API now ....");
		  return
	  template.getForObject("http://localhost:5112/getStudents2",List.class); 
	}
	 
}

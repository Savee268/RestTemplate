package com.RestTemplateController;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
public class RestTemplateController {
	@Autowired
	RestTemplate rt;
	@GetMapping(value="/hello")
	public String gethello() {
		String url="http://localhost:8080/get";
		ResponseEntity<String>a=rt.exchange(url,HttpMethod.GET,null,String.class);
		String b=a.getBody();
		return b;
	}

		@GetMapping(value="/Hello")
		public List<PojoEmployee>getEmp() {
			String url="http://localhost:8787/Emp/api/Emps";
			ResponseEntity<List<PojoEmployee>>a=rt.exchange(url, HttpMethod.GET,null
					,new ParameterizedTypeReference<List<PojoEmployee>>(){});
			List<PojoEmployee>b=a.getBody();
			return b;
		}
		
		
	}
	



package com.lb.cont;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
public class HomeController {

	@Autowired
	private RestTemplate restTemplate;

	String url = "https://automationexercise.com/api/productsList";

	@GetMapping("/")
	public String getthird() {
		String response = restTemplate.getForObject(url, String.class);
		return response;
	}

}

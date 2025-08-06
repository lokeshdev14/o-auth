package com.lokesh.oauth.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class OauthController {

	@GetMapping("/greet")
	public String greet()
	{
		return "hello your url is working";
	}
}

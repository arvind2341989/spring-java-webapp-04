package com.codegnan.app.springjavawebapp04.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomePageController {
	@GetMapping({"/", "/home"})
	public String getHomePage() {
		String viewName = "WEB-INF/views/home-page.jsp"; 
		
		return viewName;
	}
}
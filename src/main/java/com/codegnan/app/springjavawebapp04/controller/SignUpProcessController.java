package com.codegnan.app.springjavawebapp04.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.codegnan.app.springjavawebapp04.entity.Employee;
import com.codegnan.app.springjavawebapp04.service.EmployeeService;

@Controller
public class SignUpProcessController {
	private EmployeeService employeeService;
	
	@Autowired
	public SignUpProcessController(EmployeeService employeeService) {
		this.employeeService = employeeService;
	}
	
	@GetMapping("/signup")
	public String getSignUpPage() {
		String viewName = "WEB-INF/views/signup-form.jsp"; 
		
		return viewName;
	}

	@PostMapping("/signup")
	public String performSignUpOperation(@ModelAttribute Employee employee) {
		String viewName = "";
		
		boolean signUpStatus = employeeService.signUpEmployee(employee);
		
		if (signUpStatus) {
			viewName = "WEB-INF/views/signup-success.jsp";
		} else {
			viewName = "WEB-INF/views/signup-failure.jsp";
		}
		
		return viewName;
	}
}
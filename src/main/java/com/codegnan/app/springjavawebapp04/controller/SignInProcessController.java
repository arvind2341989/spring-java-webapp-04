package com.codegnan.app.springjavawebapp04.controller;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.codegnan.app.springjavawebapp04.entity.Employee;
import com.codegnan.app.springjavawebapp04.service.EmployeeService;

@Controller
public class SignInProcessController {
	private EmployeeService employeeService;
	
	@Autowired
	public SignInProcessController(EmployeeService employeeService) {
		this.employeeService = employeeService;
	}
	
	@GetMapping("/signin")
	public String getSignInPage() {
		String viewName = "WEB-INF/views/signin-form.jsp"; 
		
		return viewName;
	}

	@PostMapping("/signin")
	public String performSignInOperation(@ModelAttribute Employee employee, HttpSession httpSession) {
		String viewName = "";
		
		boolean signUpStatus = employeeService.signInEmployee(employee);
		
		if (signUpStatus) {
			httpSession.setAttribute("EMPLOYEEDATA", employee);
			
			viewName = "WEB-INF/views/signin-success.jsp";
		} else {
			viewName = "WEB-INF/views/signin-failure.jsp";
		}
		
		return viewName;
	}
}
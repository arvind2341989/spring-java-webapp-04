package com.codegnan.app.springjavawebapp04.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.codegnan.app.springjavawebapp04.dao.EmployeeDao;
import com.codegnan.app.springjavawebapp04.entity.Employee;

@Component
public class EmployeeService {
	private EmployeeDao employeeDao;
	
	@Autowired
	private EmployeeService(EmployeeDao employeeDao) {
		this.employeeDao = employeeDao;
	}
	
	public boolean signUpEmployee(Employee employee) {
		return employeeDao.insertEmployee(employee);
	}
	
	public boolean signInEmployee(Employee employee) {
		return employeeDao.searchEmployeeByEmailAndPassword(employee);
	}
}
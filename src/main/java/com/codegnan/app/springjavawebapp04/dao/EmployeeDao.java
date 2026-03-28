package com.codegnan.app.springjavawebapp04.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.codegnan.app.springjavawebapp04.entity.Employee;

@Component
public class EmployeeDao {
	private SessionFactory sessionFactory;
	
	@Autowired
	public EmployeeDao(SessionFactory sessionFactory) {
		this.sessionFactory = sessionFactory;
	}
	
	public boolean insertEmployee(Employee employee) {
		boolean isInsertSuccessful = false;

		Session session = sessionFactory.openSession();
		Transaction transaction = session.beginTransaction();
		
		session.persist(employee);
		transaction.commit();
		isInsertSuccessful = true;
		
		session.close();

		return isInsertSuccessful;
	}
	
	public boolean searchEmployeeByEmailAndPassword(Employee employee) {
		boolean isSearchSuccessful = false;

		Session session = sessionFactory.openSession();
		
		String hql = "FROM Employee e WHERE e.emailAddress='" + employee.getEmailAddress() + "' AND e.loginPassword='" + employee.getLoginPassword() + "'";
		
		Query<Employee> query = session.createQuery(hql);
		List<Employee> list = query.list();
		if (!(list.isEmpty())) {
			isSearchSuccessful = true;
			
			Employee emp = list.get(0);			
			employee.setEmployeeId(emp.getEmployeeId());
			employee.setFirstName(emp.getFirstName());
			employee.setLastName(emp.getLastName());
			employee.setDateOfJoining(emp.getDateOfJoining());
		}
		
		session.close();

		return isSearchSuccessful;
	}
}
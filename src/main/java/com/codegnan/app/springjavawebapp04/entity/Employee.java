package com.codegnan.app.springjavawebapp04.entity;

import java.util.Objects;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "employee_information")
public class Employee {
	@Id
	@Column(name = "employee_id")
	private int employeeId;
	@Column(name = "first_name")
	private String firstName;
	@Column(name = "last_name")
	private String lastName;
	@Column(name = "date_of_joining")
	private String dateOfJoining;
	@Column(name = "email_address")
	private String emailAddress;
	@Column(name = "login_password")
	private String loginPassword;
	
	public Employee() {
	}

	public Employee(int employeeId, String firstName, String lastName, String dateOfJoining, String emailAddress, String loginPassword) {
		this.employeeId = employeeId;
		this.firstName = firstName;
		this.lastName = lastName;
		this.dateOfJoining = dateOfJoining;
		this.emailAddress = emailAddress;
		this.loginPassword = loginPassword;
	}

	public int getEmployeeId() {
		return employeeId;
	}

	public String getFirstName() {
		return firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public String getDateOfJoining() {
		return dateOfJoining;
	}

	public String getEmailAddress() {
		return emailAddress;
	}

	public String getLoginPassword() {
		return loginPassword;
	}

	public void setEmployeeId(int employeeId) {
		this.employeeId = employeeId;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public void setDateOfJoining(String dateOfJoining) {
		this.dateOfJoining = dateOfJoining;
	}

	public void setEmailAddress(String emailAddress) {
		this.emailAddress = emailAddress;
	}

	public void setLoginPassword(String loginPassword) {
		this.loginPassword = loginPassword;
	}
	
	@Override
	public String toString() {
		return "Employee [employeeId=" + employeeId + ", firstName=" + firstName + ", lastName=" + lastName
				+ ", dateOfJoining=" + dateOfJoining + ", emailAddress=" + emailAddress + ", loginPassword="
				+ loginPassword + "]";
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Employee other = (Employee) obj;
		return Objects.equals(dateOfJoining, other.dateOfJoining) && Objects.equals(emailAddress, other.emailAddress)
				&& employeeId == other.employeeId && Objects.equals(firstName, other.firstName)
				&& Objects.equals(lastName, other.lastName) && Objects.equals(loginPassword, other.loginPassword);
	}
	
	@Override
	public int hashCode() {
		return Objects.hash(dateOfJoining, emailAddress, employeeId, firstName, lastName, loginPassword);
	}
}
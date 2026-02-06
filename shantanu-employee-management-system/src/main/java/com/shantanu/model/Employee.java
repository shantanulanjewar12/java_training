package com.shantanu.model;

import java.io.Serializable;

public abstract class Employee implements Serializable {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private int id;
	private String name;
	private String city;
	private String state;
	private double salary;
	private String employeeType;

	public Employee(int id, String name, String city, String state, double salary, String type) {
		this.id = id;
		this.name = name;
		this.city = city;
		this.state = state;
		this.salary = salary;
		this.employeeType = type;
	}

	public int getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public String getCity() {
		return city;
	}

	public String getState() {
		return state;
	}

	public double getSalary() {
		return salary;
	}

	public String getEmployeeType() {
		return employeeType;
	}

	public void setName(String name) {
		this.name = name;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public void setState(String state) {
		this.state = state;
	}

	@Override
	public String toString() {
		return id + " | " + name + " | " + city + " | " + state + " | " + employeeType + " | " + salary;
	}
}

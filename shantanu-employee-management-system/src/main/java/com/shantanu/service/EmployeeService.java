package com.shantanu.service;

import java.util.*;
import com.shantanu.dao.EmployeeDAO;
import com.shantanu.model.Employee;

public class EmployeeService {
	private EmployeeDAO dao = new EmployeeDAO();

	public void add(Employee e) {
		if (dao.getById(e.getId()) != null)
			return;
		dao.add(e);
	}

	public List<Employee> getAll() {
		return dao.getAll();
	}

	public Employee getById(int id) {
		return dao.getById(id);
	}

	public List<Employee> getByName(String name) {
		return dao.getAll().stream().filter(e -> e.getName().equalsIgnoreCase(name)).toList();
	}

	public List<Employee> getByState(String state) {
		return dao.getAll().stream().filter(e -> e.getState().equalsIgnoreCase(state)).toList();
	}

	public List<Employee> getByType(String type) {
		return dao.getAll().stream().filter(e -> e.getEmployeeType().equalsIgnoreCase(type)).toList();
	}

	public void saveAll() {
		dao.save();
	}
}
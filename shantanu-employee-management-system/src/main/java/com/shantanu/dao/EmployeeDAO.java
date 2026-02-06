
package com.shantanu.dao;

import java.util.*;
import com.shantanu.model.Employee;
import com.shantanu.util.SerializationUtil;

public class EmployeeDAO {

    private ArrayList<Employee> list;

    public EmployeeDAO() {
        list = SerializationUtil.load();
    }

    public void save() {
        SerializationUtil.save(list);
    }

    public boolean add(Employee e) {
        return list.add(e);
    }

    public ArrayList<Employee> getAll() {
        return list;
    }

    public Employee getById(int id) {
        return list.stream()
                .filter(e -> e.getId() == id)
                .findFirst().orElse(null);
    }

    public boolean delete(int id) {
        return list.removeIf(e -> e.getId() == id);
    }
}

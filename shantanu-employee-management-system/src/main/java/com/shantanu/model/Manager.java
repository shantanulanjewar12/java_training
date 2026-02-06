package com.shantanu.model;


public class Manager extends Employee {

    public Manager(int id, String name, String city, String state) {
        super(id, name, city, state, 1000 * 2, "Manager");
    }
}

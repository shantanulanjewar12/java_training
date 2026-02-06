
package com.shantanu.model;

public class Developer extends Employee {

    public Developer(int id, String name, String city, String state) {
        super(id, name, city, state, 1000 * 1.5, "Developer");
    }
}

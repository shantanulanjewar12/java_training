package com.shantanu.util;

import java.io.*;
import java.util.ArrayList;
import com.shantanu.model.Employee;

public class SerializationUtil {

    private static final String FILE = "employees.ser";

    public static void save(ArrayList<Employee> list) {
        try(ObjectOutputStream oos =
            new ObjectOutputStream(new FileOutputStream(FILE))) {

            oos.writeObject(list);

        } catch(Exception e) {
            e.printStackTrace();
        }
    }

    public static ArrayList<Employee> load() {

        File f = new File(FILE);
        if(!f.exists()) return new ArrayList<>();

        try(ObjectInputStream ois =
            new ObjectInputStream(new FileInputStream(FILE))) {

            return (ArrayList<Employee>) ois.readObject();

        } catch(Exception e) {
            return new ArrayList<>();
        }
    }
}

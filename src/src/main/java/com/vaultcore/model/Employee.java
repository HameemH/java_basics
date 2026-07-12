package com.vaultcore.model;

public class Employee extends Person {

    private String department;
    private double salary;

    public Employee(Long id,
                    String name,
                    String department,
                    double salary) {

        super(id, name);

        this.department = department;
        this.salary = salary;
    }

    public String getDepartment() {
        return department;
    }

    public double getSalary() {
        return salary;
    }

    @Override
    public String toString() {

        return "Employee{id="
                + getId()
                + ", name='"
                + getName()
                + "', department='"
                + department
                + "', salary="
                + salary
                + "}";
    }
}
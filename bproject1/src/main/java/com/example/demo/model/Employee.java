package com.example.demo.model;

import jakarta.persistence.*;

@Entity
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private int age;
    private String designation;
    private double salary;

    public Employee() {}

    public Employee(String name, int age, String designation) {
        validateName(name);
        this.name = name;
        this.age = age;
        this.designation = designation;
        setSalaryByDesignation(designation);
    }

    // ✅ Name must NOT have more than 2 whitespaces
    private void validateName(String name) {
        long spaces = name.chars().filter(ch -> ch == ' ').count();
        if (spaces > 2) {
            throw new IllegalArgumentException(
                "Name must not contain more than 2 whitespaces"
            );
        }
    }

    private void setSalaryByDesignation(String designation) {
        switch (designation.toLowerCase()) {
            case "programmer" -> this.salary = 20000;
            case "manager" -> this.salary = 25000;
            case "tester" -> this.salary = 15000;
            default -> this.salary = 0;
        }
    }

    // ✅ Increment must be between 1–10%
    public void raiseSalary(double percent) {
        if (percent < 1 || percent > 10) {
            throw new IllegalArgumentException(
                "Salary increment must be between 1 and 10 percent"
            );
        }
        this.salary += this.salary * percent / 100;
    }

    // Getters & setters
    public Long getId() { return id; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public String getDesignation() { return designation; }
    public double getSalary() { return salary; }

    public void setAge(int age) { this.age = age; }

    public void setDesignation(String designation) {
        this.designation = designation;
        setSalaryByDesignation(designation);
    }
}

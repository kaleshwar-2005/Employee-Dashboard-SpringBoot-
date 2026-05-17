package com.example.demo.model;

public class Employee {
    private int empId;
    private String name;
    private String email;
    private int age;
    private String gender;
    private String department;

    public Employee(int empId, String name, String email, int age, String gender, String department) {
        this.empId = empId;
        this.name = name;
        this.email = email;
        this.age = age;
        this.gender = gender;
        this.department = department;
    }

    public Employee(){

    }

    public int getEmpId() {
        return empId;
    }

    public void setEmpId(int empId) {
        this.empId = empId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }
}
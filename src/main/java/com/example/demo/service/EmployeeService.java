package com.example.demo.service;

import com.example.demo.mapper.EmployeeMapper;
import com.example.demo.model.Employee;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeMapper employeeMapper;

    // Get all employees
    public List<Employee> getAllEmployees() {
        return employeeMapper.getAll();
    }

    // Get employee by ID
    public Employee getEmployeeById(int id) {
        return employeeMapper.getById(id);
    }

    // Add employee
    public void addEmployee(Employee employee) {
        employeeMapper.addEmployee(employee);
    }

    // Update employee
    public void updateEmployee(Employee employee) {
        employeeMapper.updateEmployee(employee);
    }

    // Delete employee
    public void deleteEmployee(int empId) {
        employeeMapper.deleteById(empId);
    }
}
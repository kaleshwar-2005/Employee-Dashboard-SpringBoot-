package com.example.demo.mapper;

import com.example.demo.model.Employee;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface EmployeeMapper {

    // Get all employees
    @Select("SELECT * FROM employee")
    List<Employee> getAll();

    // Get employee by ID
    @Select("SELECT * FROM employee WHERE emp_id = #{id}")
    Employee getById(@Param("id") int id);

    // Add employee
    @Insert("""
        INSERT INTO employee(name, email, age, gender, department)
        VALUES(#{name}, #{email}, #{age}, #{gender}, #{department})
    """)
    void addEmployee(Employee employee);

    // Update employee
    @Update("""
        UPDATE employee
        SET name = #{name},
            email = #{email},
            age = #{age},
            gender = #{gender},
            department = #{department}
        WHERE emp_id = #{empId}
    """)
    void updateEmployee(Employee employee);

    // Delete employee
    @Delete("DELETE FROM employee WHERE emp_id = #{empId}")
    void deleteById(@Param("empId") int empId);
}
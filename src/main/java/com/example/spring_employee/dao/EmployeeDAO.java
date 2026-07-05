package com.example.spring_employee.dao;

import com.example.spring_employee.entity.Employee;

import java.util.List;

public interface EmployeeDAO {

    List<Employee> findAll();
}

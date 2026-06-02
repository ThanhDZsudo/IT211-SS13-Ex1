package com.example.miniproject.service;


import com.example.miniproject.expection.ResourceNotFoundException;
import com.example.miniproject.model.Employee;
import jakarta.annotation.PostConstruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class EmployeeService {

    private static final Logger logger = LoggerFactory.getLogger(EmployeeService.class);

    private final List<Employee> employees = new ArrayList<>();

    private Long nextId = 1L;

    @PostConstruct
    public void initData() {

        employees.add(new Employee(nextId++, "Nguyen Van A", "Engineering", 15000000.0));
        employees.add(new Employee(nextId++, "Tran Thi B", "Human Resources", 12000000.0));
        employees.add(new Employee(nextId++, "Le Van C", "Finance", 13500000.0));
        employees.add(new Employee(nextId++, "Pham Thi D", "Marketing", 11000000.0));
        employees.add(new Employee(nextId++, "Hoang Van E", "Engineering", 18000000.0));

    }

    public List<Employee> getAllEmployees() {
        return employees;
    }

    public Employee getEmployeeById(Long id) {

        for (Employee employee : employees) {
            if (employee.getId().equals(id)) {
                return employee;
            }
        }

        logger.warn("Employee not found with id: {}", id);

        throw new ResourceNotFoundException("Employee not found with id: " + id);
    }

    public Employee addEmployee(Employee employee) {

        employee.setId(nextId++);

        employees.add(employee);

        return employee;
    }

    public Employee updateEmployee(Long id, Employee updatedEmployee) {

        Employee existingEmployee = getEmployeeById(id);

        existingEmployee.setFullName(updatedEmployee.getFullName());
        existingEmployee.setDepartment(updatedEmployee.getDepartment());
        existingEmployee.setSalary(updatedEmployee.getSalary());

        return existingEmployee;
    }

    public void deleteEmployee(Long id) {

        Employee employee = getEmployeeById(id);

        employees.remove(employee);
    }

}
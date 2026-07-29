package org.example.service;

import org.example.model.Employee;
import java.util.List;
import java.util.Optional;

public interface EmployeeService {

    void registerEmployee(Employee employee);

    List<Employee> getAllEmployees();

    Optional<Employee> getEmployeeById(int id);

    void updateEmployee(Employee employee);

    void deleteEmployee(int id);
}


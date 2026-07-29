package org.example.repository;

import org.example.model.Employee;
import java.util.List;
import java.util.Optional;

public interface EmployeeRepository {

    void addEmployee(Employee employee);

    List<Employee> getAllEmployees();

    Optional<Employee> getEmployeeById(int id);

    void updateEmployee(Employee employee);

    void deleteEmployee(int id);
}


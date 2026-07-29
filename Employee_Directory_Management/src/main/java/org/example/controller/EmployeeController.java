package org.example.controller;

import org.example.model.Employee;
import org.example.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/employees")
@CrossOrigin(origins = "*")
public class EmployeeController {

    private final EmployeeService employeeService;

    @Autowired
    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    // ─────────────────────────────────────────────────────────────
    // 1. GET ALL EMPLOYEES
    // GET: /api/employees
    // ─────────────────────────────────────────────────────────────
    @GetMapping
    public ResponseEntity<Map<String, Object>> getAllEmployees() {
        try {
            List<Employee> employees = employeeService.getAllEmployees();
            Map<String, Object> response = new HashMap<>();
            response.put("status", "success");
            response.put("message", "Retrieved all employees");
            response.put("count", employees.size());
            response.put("data", employees);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> error = new HashMap<>();
            error.put("status", "error");
            error.put("message", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
        }
    }

    // ─────────────────────────────────────────────────────────────
    // 2. GET EMPLOYEE BY ID
    // GET: /api/employees/{id}
    // ─────────────────────────────────────────────────────────────
    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getEmployeeById(@PathVariable("id") int id) {
        Optional<Employee> employee = employeeService.getEmployeeById(id);
        Map<String, Object> response = new HashMap<>();

        if (employee.isPresent()) {
            response.put("status", "success");
            response.put("message", "Employee found");
            response.put("data", employee.get());
            return ResponseEntity.ok(response);
        } else {
            response.put("status", "error");
            response.put("message", "Employee with ID " + id + " not found");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
    }

    // ─────────────────────────────────────────────────────────────
    // 3. CREATE NEW EMPLOYEE
    // POST: /api/employees
    // ─────────────────────────────────────────────────────────────
    @PostMapping
    public ResponseEntity<Map<String, Object>> addEmployee(@RequestBody Employee employee) {
        Map<String, Object> response = new HashMap<>();
        try {
            employeeService.registerEmployee(employee);
            response.put("status", "success");
            response.put("message", "Employee '" + employee.getName() + "' registered successfully");
            response.put("data", employee);
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (Exception e) {
            response.put("status", "error");
            response.put("message", "Failed to register employee: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }
    }

    // ─────────────────────────────────────────────────────────────
    // 4. UPDATE EMPLOYEE
    // PUT: /api/employees/{id}
    // ─────────────────────────────────────────────────────────────
    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> updateEmployee(
            @PathVariable("id") int id,
            @RequestBody Employee employee) {
        Map<String, Object> response = new HashMap<>();

        Optional<Employee> existing = employeeService.getEmployeeById(id);
        if (existing.isPresent()) {
            employee.setId(id);
            employeeService.updateEmployee(employee);
            response.put("status", "success");
            response.put("message", "Employee '" + employee.getName() + "' updated successfully");
            response.put("data", employee);
            return ResponseEntity.ok(response);
        } else {
            response.put("status", "error");
            response.put("message", "Employee with ID " + id + " not found");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
    }

    // ─────────────────────────────────────────────────────────────
    // 5. DELETE EMPLOYEE
    // DELETE: /api/employees/{id}
    // ─────────────────────────────────────────────────────────────
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> deleteEmployee(@PathVariable("id") int id) {
        Map<String, Object> response = new HashMap<>();

        Optional<Employee> employee = employeeService.getEmployeeById(id);
        if (employee.isPresent()) {
            String name = employee.get().getName();
            employeeService.deleteEmployee(id);
            response.put("status", "success");
            response.put("message", "Employee '" + name + "' deleted successfully");
            response.put("deletedId", id);
            return ResponseEntity.ok(response);
        } else {
            response.put("status", "error");
            response.put("message", "Employee with ID " + id + " not found");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
    }

    // ─────────────────────────────────────────────────────────────
    // 6. UPDATE DEPARTMENT OR SALARY
    // PATCH: /api/employees/{id}
    // ─────────────────────────────────────────────────────────────
    @PatchMapping("/{id}")
    public ResponseEntity<Map<String, Object>> partialUpdate(
            @PathVariable("id") int id,
            @RequestBody Map<String, Object> updates) {
        Map<String, Object> response = new HashMap<>();

        Optional<Employee> employee = employeeService.getEmployeeById(id);
        if (employee.isPresent()) {
            Employee emp = employee.get();

            // Update department if provided
            if (updates.containsKey("department")) {
                emp.setDepartment((String) updates.get("department"));
            }

            // Update salary if provided
            if (updates.containsKey("salary")) {
                emp.setSalary(Double.parseDouble(updates.get("salary").toString()));
            }

            // Update other fields if provided
            if (updates.containsKey("name")) {
                emp.setName((String) updates.get("name"));
            }
            if (updates.containsKey("email")) {
                emp.setEmail((String) updates.get("email"));
            }
            if (updates.containsKey("phone")) {
                emp.setPhone((String) updates.get("phone"));
            }
            if (updates.containsKey("position")) {
                emp.setPosition((String) updates.get("position"));
            }

            employeeService.updateEmployee(emp);
            response.put("status", "success");
            response.put("message", "Employee with ID " + id + " updated successfully");
            response.put("data", emp);
            return ResponseEntity.ok(response);
        } else {
            response.put("status", "error");
            response.put("message", "Employee with ID " + id + " not found");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
    }

    // ─────────────────────────────────────────────────────────────
    // 7. SEARCH BY EMAIL
    // GET: /api/employees/search?email=xyz@bank.com
    // ─────────────────────────────────────────────────────────────
    @GetMapping("/search/by-department")
    public ResponseEntity<Map<String, Object>> searchByDepartment(
            @RequestParam("department") String department) {
        Map<String, Object> response = new HashMap<>();
        List<Employee> employees = employeeService.getAllEmployees();
        List<Employee> filtered = employees.stream()
                .filter(e -> e.getDepartment() != null && e.getDepartment().equalsIgnoreCase(department))
                .toList();

        response.put("status", "success");
        response.put("message", "Search results for department: " + department);
        response.put("count", filtered.size());
        response.put("data", filtered);
        return ResponseEntity.ok(response);
    }
}


package com.example.demo.service;

import com.example.demo.model.Employee;
import com.example.demo.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final EmailService emailService;

    public List<Employee> getAllEmployees() {
        log.info("Fetching all employees");
        return employeeRepository.findAll();
    }

    public Optional<Employee> getEmployeeById(Long id) {
        log.info("Fetching employee with id: {}", id);
        return employeeRepository.findById(id);
    }

    public Employee createEmployee(Employee employee) {
        log.info("Creating new employee: {} {}", employee.getFirstName(), employee.getLastName());
        
        Employee savedEmployee = employeeRepository.save(employee);
        log.info("Employee created successfully with id: {}", savedEmployee.getId());
        
        // Send welcome email asynchronously
        try {
            emailService.sendWelcomeEmail(savedEmployee);
        } catch (Exception e) {
            log.error("Failed to trigger welcome email for: {}", savedEmployee.getEmail());
        }
        
        return savedEmployee;
    }

    public Employee updateEmployee(Long id, Employee employeeUpdate) {
        log.info("Updating employee with id: {}", id);
        
        return employeeRepository.findById(id)
                .map(employee -> {
                    employee.setFirstName(employeeUpdate.getFirstName());
                    employee.setLastName(employeeUpdate.getLastName());
                    employee.setEmail(employeeUpdate.getEmail());
                    employee.setDepartment(employeeUpdate.getDepartment());
                    employee.setPosition(employeeUpdate.getPosition());
                    employee.setSalary(employeeUpdate.getSalary());
                    return employeeRepository.save(employee);
                })
                .orElseThrow(() -> new RuntimeException("Employee not found with id: " + id));
    }

    public void deleteEmployee(Long id) {
        log.info("Deleting employee with id: {}", id);
        employeeRepository.deleteById(id);
    }

    public List<Employee> getEmployeesByDepartment(String department) {
        log.info("Fetching employees by department: {}", department);
        return employeeRepository.findByDepartmentIgnoreCase(department);
    }
}
package com.example.demo.controller;

import com.example.demo.model.Employee;
import com.example.demo.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jakarta.validation.Valid;
import java.util.List;

@Controller
@RequestMapping("/")
@RequiredArgsConstructor
public class EmployeeWebController {

    private final EmployeeService employeeService;

    @GetMapping
    public String homepage() {
        return "redirect:/employees";
    }

    @GetMapping("/employees")
    public String listEmployees(Model model) {
        List<Employee> employees = employeeService.getAllEmployees();
        model.addAttribute("employees", employees);
        model.addAttribute("employee", new Employee());
        return "employees";
    }

    @PostMapping("/employees")
    public String createEmployee(@Valid @ModelAttribute Employee employee, 
                               BindingResult result, 
                               RedirectAttributes redirectAttributes,
                               Model model) {
        if (result.hasErrors()) {
            List<Employee> employees = employeeService.getAllEmployees();
            model.addAttribute("employees", employees);
            return "employees";
        }

        try {
            employeeService.createEmployee(employee);
            redirectAttributes.addFlashAttribute("successMessage", 
                "Employee created successfully! Welcome email sent to " + employee.getEmail());
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", 
                "Error creating employee: " + e.getMessage());
        }

        return "redirect:/employees";
    }

    @GetMapping("/employees/{id}/edit")
    public String editEmployeeForm(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        return employeeService.getEmployeeById(id)
                .map(employee -> {
                    model.addAttribute("employee", employee);
                    return "edit-employee";
                })
                .orElseGet(() -> {
                    redirectAttributes.addFlashAttribute("errorMessage", "Employee not found");
                    return "redirect:/employees";
                });
    }

    @PostMapping("/employees/{id}")
    public String updateEmployee(@PathVariable Long id, 
                               @Valid @ModelAttribute Employee employee,
                               BindingResult result,
                               RedirectAttributes redirectAttributes,
                               Model model) {
        if (result.hasErrors()) {
            model.addAttribute("employee", employee);
            return "edit-employee";
        }

        try {
            employeeService.updateEmployee(id, employee);
            redirectAttributes.addFlashAttribute("successMessage", "Employee updated successfully!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Error updating employee: " + e.getMessage());
        }

        return "redirect:/employees";
    }

    @PostMapping("/employees/{id}/delete")
    public String deleteEmployee(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            employeeService.deleteEmployee(id);
            redirectAttributes.addFlashAttribute("successMessage", "Employee deleted successfully!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Error deleting employee: " + e.getMessage());
        }

        return "redirect:/employees";
    }

    @GetMapping("/employees/department/{department}")
    public String employeesByDepartment(@PathVariable String department, Model model) {
        List<Employee> employees = employeeService.getEmployeesByDepartment(department);
        model.addAttribute("employees", employees);
        model.addAttribute("employee", new Employee());
        model.addAttribute("filterDepartment", department);
        return "employees";
    }
}
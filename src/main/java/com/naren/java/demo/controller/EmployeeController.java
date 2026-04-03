package com.naren.java.demo.controller;

import com.naren.java.demo.model.Employee;
import com.naren.java.demo.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class EmployeeController {

    @Autowired
    EmployeeService employeeService;

    @PostMapping("/addEmp")
    public Employee ceateEmployee(@RequestBody Employee employee) {
        return employeeService.ceateEmployee(employee);
    }

    @GetMapping("/emp/{id}")
    public Employee getEmployee(@PathVariable int id) {
            return employeeService.getEmployee(id);
    }

    @GetMapping("/allEmp")
    public List<Employee> getAllEmployee() {
        return employeeService.getAllEmployee();

    }


    @PutMapping("update/{empId}")
    public Employee updateEmployee(@RequestBody Employee employee, @PathVariable int empId) {
        return employeeService.updateEmployee(employee, empId);

    }

    //delete employee
    @DeleteMapping("/delete/{empId}")
    public String deleteEmployee(@PathVariable int empId) {
        employeeService.deleteEmployee(empId);
        return "Employee deleted successfully test";
    }

}

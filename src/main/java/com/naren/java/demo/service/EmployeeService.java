package com.naren.java.demo.service;

import com.naren.java.demo.exception.EmployeeNotFoundException;
import com.naren.java.demo.model.Employee;
import com.naren.java.demo.repository.EmployeeRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {

    @Autowired
    EmployeeRepo employeeRepo;

    public Employee ceateEmployee(Employee employee) {
        return employeeRepo.save(employee);
    }

    public Employee getEmployee(int id) {

        return employeeRepo.findById(id).
				orElseThrow(() -> new EmployeeNotFoundException("Employee not found with id : " + id));

    }

    //get all employees
    public List<Employee> getAllEmployee() {
        return employeeRepo.findAll();

    }


    public String deleteEmployee(int empId) {
        employeeRepo.deleteById(empId);
        return "Deleted Succesfully ";

    }

    public Employee updateEmployee(Employee employee, int empId) {

        Optional<Employee> empFromDb = employeeRepo.findById(empId);
        Employee emp = empFromDb.get();

        emp.setEmpName(employee.getEmpName());
        emp.setEmpEmail(employee.getEmpEmail());

        return employeeRepo.save(emp);

    }

}

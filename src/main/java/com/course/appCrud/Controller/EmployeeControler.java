package com.course.appCrud.Controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.course.appCrud.Entity.Employee;
import com.course.appCrud.Repository.EmployeeRepository;

@Controller
@RequestMapping("/employee")
public class EmployeeControler {
    
    private final EmployeeRepository employeeRepository;

    public EmployeeControler(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @GetMapping("/show")
    public String showListEmployee(Model showListModel){
        List<Employee> listEmployee = employeeRepository.findAll();

        showListModel.addAttribute("employees", listEmployee);
        return "list-employee";
    }
}
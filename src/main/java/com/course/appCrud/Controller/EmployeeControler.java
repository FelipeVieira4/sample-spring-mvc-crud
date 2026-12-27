package com.course.appCrud.Controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import com.course.appCrud.Entity.Employee;
import com.course.appCrud.Repository.EmployeeRepository;
import com.course.appCrud.Service.EmployeeService;
import org.springframework.web.bind.annotation.PostMapping;


@Controller
@RequestMapping("/employees")
public class EmployeeControler {
    
    private final EmployeeRepository employeeRepository;
    private final EmployeeService employeeService;
    

    public EmployeeControler(EmployeeRepository employeeRepository,
                             EmployeeService employeeService) {
        this.employeeRepository = employeeRepository;
        this.employeeService = employeeService;
    }

    @GetMapping("/show")
    public String showListEmployee(Model showListModel){
        List<Employee> listEmployee = employeeRepository.findAll();

        showListModel.addAttribute("employees", listEmployee);
        return "list-employee";
    }

    @GetMapping("/showFormAddEmployee")
    public String showFormAddEmployee(Model showListModel){
        showListModel.addAttribute("employee", new Employee());
        return "employee-form";
    }

    @PostMapping("/save")
    public String saveEmployee(@ModelAttribute("employee") Employee newEmployee) {
        
        employeeService.save(newEmployee);
        return "redirect:/employees/show";
    }
    
}
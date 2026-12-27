package com.course.appCrud.Service;

import org.springframework.stereotype.Service;
import com.course.appCrud.Entity.Employee;
import com.course.appCrud.Repository.EmployeeRepository;

@Service
public class EmployeeService {
    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }


    public Employee save(Employee newEmployee){
        if (newEmployee==null){
            throw new IllegalArgumentException("Dados do novo empregado não informado");
        }

        return employeeRepository.save(newEmployee);
    }
}

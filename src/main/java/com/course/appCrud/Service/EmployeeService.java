package com.course.appCrud.Service;

import java.lang.classfile.ClassFile.Option;
import java.util.Optional;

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

    public void delete(Long employeeId){
        if (employeeId==null){
            throw new IllegalArgumentException("ID do empregado para deletar não informado");
        }

        Optional<Employee> employee = employeeRepository.findById(employeeId);
        if (employee.isPresent()){
            employeeRepository.delete(employee.get());
        }

        return;
    }
}

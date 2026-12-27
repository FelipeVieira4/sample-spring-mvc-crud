package com.course.appCrud.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.course.appCrud.Entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    
}

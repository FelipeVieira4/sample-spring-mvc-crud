package com.course.appCrud;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.course.appCrud.Entity.Employee;
import com.course.appCrud.Repository.EmployeeRepository;

@SpringBootApplication
public class AppCrudApplication implements CommandLineRunner{

	private final EmployeeRepository employeeRepository;

	public AppCrudApplication(EmployeeRepository employeeRepository) {
		this.employeeRepository = employeeRepository;
	}

	public static void main(String[] args) {
		SpringApplication.run(AppCrudApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		if (employeeRepository.findAll().isEmpty()){
			employeeRepository.save(new Employee("José Alveira","josealveira@gmail.com"));
			employeeRepository.save(new Employee("Ana Maria","anaMaria@gmail.com"));
			employeeRepository.save(new Employee("TiagoAlves","tiagoAlves123@gmail.com"));
		}
	}

}

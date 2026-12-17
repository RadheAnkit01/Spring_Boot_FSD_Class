package com.example.CustomIdGenerator;

import com.example.CustomIdGenerator.entity.Employee;
import com.example.CustomIdGenerator.repository.EmployeeRepository;
import lombok.AllArgsConstructor;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@AllArgsConstructor
public class CustomIdGeneratorApplication implements ApplicationRunner {
	private EmployeeRepository employeeRepository;
	public static void main(String[] args) {
		SpringApplication.run(CustomIdGeneratorApplication.class, args);
	}

	@Override
	public void run(ApplicationArguments args) throws Exception {
		Employee employee = Employee.builder()
				.name("hasan")
				.email("hasan@gmail.com")
				.build();

		employeeRepository.save(employee);
	}
}

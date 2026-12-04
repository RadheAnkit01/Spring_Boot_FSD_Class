package com.pwioi.h2_database_setup;

import lombok.AllArgsConstructor;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@AllArgsConstructor
public class H2DatabaseSetupApplication implements ApplicationRunner {
	// to open h2 database dashboard
	// run this project
	// go to - http://localhost:8080/h2-console
	// then enter your jdbc url according to properties file i.e. - jdbc:h2:mem:testdb
	// then test and connect
	// you are ready

	private final StudentJpa studentJpa;


	public static void main(String[] args) {
		SpringApplication.run(H2DatabaseSetupApplication.class, args);
	}


	@Override
	public void run(ApplicationArguments args) throws Exception {
		studentJpa.save(new Student(1,"Ankit", "New Delhi"));
	}
}

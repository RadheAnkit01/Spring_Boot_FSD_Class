package com.pwioi.nov30_logging_and_JPA;

import com.pwioi.nov30_logging_and_JPA.entity.User;
import com.pwioi.nov30_logging_and_JPA.repository.MyRepo;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.stereotype.Component;

@SpringBootApplication
public class Nov30LoggingAndJpaApplication implements ApplicationRunner {

	private final MyRepo repo;

	public Nov30LoggingAndJpaApplication(MyRepo repo) {
		this.repo = repo;
	}

	public static void main(String[] args) {
		SpringApplication.run(Nov30LoggingAndJpaApplication.class, args);
		System.out.println("Hello");
	}

	@Override
	public void run(ApplicationArguments args) throws Exception {
		repo.save(new User("Drishty", "Delhi"));
	}
}

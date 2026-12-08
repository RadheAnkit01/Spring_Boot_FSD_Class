package com.example.JPA_MySql;

import com.example.JPA_MySql.entity.Car;
import com.example.JPA_MySql.repository.CarRepo;
import lombok.AllArgsConstructor;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@AllArgsConstructor
public class JpaMySqlApplication implements ApplicationRunner {

	private CarRepo carRepo;

	public static void main(String[] args) {
		SpringApplication.run(JpaMySqlApplication.class, args);
	}

	@Override
	public void run(ApplicationArguments args) throws Exception {
		Car car1 = new Car("Porsche","Super Car","DL08A0001","Panthor Black","Radhe Ankit");
		carRepo.save(car1);
	}
}

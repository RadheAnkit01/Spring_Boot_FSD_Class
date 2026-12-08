package com.example.JPA_MySql;

import com.example.JPA_MySql.entity.Car;
import com.example.JPA_MySql.repository.CarRepo;
import jakarta.persistence.EntityNotFoundException;
import lombok.AllArgsConstructor;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.ArrayList;
import java.util.List;

@SpringBootApplication
@AllArgsConstructor
public class JpaMySqlApplication implements ApplicationRunner {

	private CarRepo carRepo;

	public static void main(String[] args) {
		SpringApplication.run(JpaMySqlApplication.class, args);
	}

	@Override
	public void run(ApplicationArguments args) throws Exception {

		// Save new car
//		Car car1 = new Car("Toyota","Toyota 2025","MH08A04301","Carbon","Hasan");
//		Car car2 = new Car("Bolero","2022","BR08B6000","Silver","Gopal");


//        List<Car> cars = List.of(car1,car2);
//		carRepo.saveAll(cars);


		// Find by Id
//		Car foundCar = carRepo.findById(1L)
//				.orElseThrow(() -> new EntityNotFoundException("Car not found with id: 1"));// L for long data type
//		System.out.println("Founded Car for Id 1: " + foundCar.getName() + ", Owner : " + foundCar.getOwner());


		// Find All cars
		List<Car> carListFound = carRepo.findAll();

		for(Car car : carListFound){
			System.out.println("Car Id : " + car.getId()+ ", Car Name : " + car.getName() + ", Owner : " + car.getOwner());
		}

		// Find multiple Ids
//		List<Car> foundMultipleCars = carRepo.findAllById(List.of(3L,6L));
//		System.out.println("Found Cars count : " + foundMultipleCars.size());


		// delete by id
//		carRepo.deleteById(1L);


		// delete multiple ids
//		carRepo.deleteAllById(List.of(1L,2L));


		//delete car Entity
//		Car foundCarToDelete = carRepo.findById(1L).get();
//		carRepo.delete(foundCarToDelete);



	}
}

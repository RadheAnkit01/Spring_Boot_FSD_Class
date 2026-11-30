package com.pwioi.Nov30;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class Nov30Application {

// 	aaj padhne wale hai ki hum different enviroment ke liye different profile kaise set kare;
//	profile -> dev , prod

//	ways of setting active profile-> yaml file, command line args, environment variable
// 	priority LOW --->> HIGH

//	to change profile from  command line arguments ->
//	./mvnw clean package
//	java -jar target/nov30-0.0.1-SNAPSHOT.jar test --spring.profiles.active=prod


	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(Nov30Application.class, args);
		PrintProfile profile =  context.getBean(PrintProfile.class);
		System.out.println(profile.toString());
	}

}

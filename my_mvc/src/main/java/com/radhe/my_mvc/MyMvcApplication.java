package com.radhe.my_mvc;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.jdbc.autoconfigure.DataSourceAutoConfiguration;

@SpringBootApplication(exclude = DataSourceAutoConfiguration.class)
public class MyMvcApplication {

	public static void main(String[] args) {
		SpringApplication.run(MyMvcApplication.class, args);
	}

}

package com.example.logbackfinal;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class LogbackfinalApplication {
	private static final Logger log = (Logger) LoggerFactory.getLogger(LogbackfinalApplication.class);
	public static void main(String[] args) {
		SpringApplication.run(LogbackfinalApplication.class, args);
		log.error("error message from log");
		log.trace("error message from log");
		log.debug("error message from log");
		log.info("error message from log");
		log.warn("error message from log");
	}

}

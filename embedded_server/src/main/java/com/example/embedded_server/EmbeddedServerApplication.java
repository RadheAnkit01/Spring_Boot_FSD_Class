package com.example.embedded_server;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;

@SpringBootApplication
public class EmbeddedServerApplication  extends SpringBootServletInitializer {

	@Override
	protected SpringApplicationBuilder configure(SpringApplicationBuilder builder) {
		return builder.sources((EmbeddedServerApplication.class));
	}

	public static void main(String[] args) {
		SpringApplication.run(EmbeddedServerApplication.class, args);
	}

}

// embedded_server, Embedded Jetty servlet container as default server in this project, learned how to run external tomcat server usign war package and run catalina.sh

// Creating Jar File for deployment

// creat jar file command
// ./mvnw clean package

// jar deployment command
// java -jar project_name.jar
// we can also use tmux in terminal for deployment jar file it will run in background until close.

// for using external server (example of tomcat external server)
// step 1 - download tomcat 11(or latest supported version), tar.gz and unzip that
//		<dependency>
//			<groupId>org.springframework.boot</groupId>
//			<artifactId>spring-boot-starter-tomcat</artifactId>
//			<scope>provided</scope>
//		</dependency>
//
//	set jar to war for packaging
//
//	extends SpringBootServletInitializer and override and return main class
//	@Override
//	protected SpringApplicationBuilder configure(SpringApplicationBuilder builder) {
//		return builder.sources((EmbeddedServerApplication.class));
//	}
// mvn clean package
//
// paste your war file in tomcat/webapps/

// go to unzziped apache-tomcat-11.1.63/bin and run cmd -> ./catalina.sh run
// now send request in browser or postman
// http://localhost:8080/embedded_server-0.0.1-SNAPSHOT/greet
// http://localhost:8080/[your war file name without .war extension]/[your endpoint]
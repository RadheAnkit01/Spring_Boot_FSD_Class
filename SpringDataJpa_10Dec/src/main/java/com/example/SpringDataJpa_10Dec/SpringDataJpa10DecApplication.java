package com.example.SpringDataJpa_10Dec;

import com.example.SpringDataJpa_10Dec.entity.Library;
import com.example.SpringDataJpa_10Dec.repository.LibraryRepository;
import lombok.AllArgsConstructor;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@AllArgsConstructor
public class SpringDataJpa10DecApplication implements ApplicationRunner {

	private final LibraryRepository libraryRepository;

	public static void main(String[] args) {
		SpringApplication.run(SpringDataJpa10DecApplication.class, args);
	}

	@Override
	public void run(ApplicationArguments args) throws Exception {
		Library library = new Library("Three Body Problem");

//		libraryRepository.save(library);
		Library lib = libraryRepository.findById(1L);
		System.out.println(lib.getBookName());
	}
}

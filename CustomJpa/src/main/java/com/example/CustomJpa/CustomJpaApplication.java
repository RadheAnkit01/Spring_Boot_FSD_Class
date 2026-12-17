package com.example.CustomJpa;

import com.example.CustomJpa.entity.Student;
import com.example.CustomJpa.repository.StudentRepository;
import lombok.AllArgsConstructor;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import java.util.List;

@SpringBootApplication
@AllArgsConstructor
public class CustomJpaApplication implements ApplicationRunner {
	private StudentRepository studentRepository;
	public static void main(String[] args) {
		SpringApplication.run(CustomJpaApplication.class, args);
	}

	@Override
	public void run(ApplicationArguments args) throws Exception {
		Student student = Student.builder()
				.name("Ankit")
				.email("ankit@gmail.com")
				.address("New Delhi")
				.phone(9834892382L)
				.build();

//		studentRepository.save(student);


//		List<Student> students = List.of(
//				Student.builder().name("Ankit Sharma").email("ankit@gmail.com").address("New Delhi").phone(9834892381L).build(),
//				Student.builder().name("Priya Verma").email("priya@gmail.com").address("Noida").phone(9834892382L).build(),
//				Student.builder().name("Rahul Gupta").email("rahul@gmail.com").address("Gurugram").phone(9834892383L).build(),
//				Student.builder().name("Sneha Singh").email("sneha@gmail.com").address("Mumbai").phone(9834892384L).build(),
//				Student.builder().name("Vikram Rao").email("vikram@gmail.com").address("Bengaluru").phone(9834892385L).build(),
//				Student.builder().name("Neha Patel").email("neha@gmail.com").address("Ahmedabad").phone(9834892386L).build(),
//				Student.builder().name("Rohan Das").email("rohan@gmail.com").address("Kolkata").phone(9834892387L).build(),
//				Student.builder().name("Pooja Nair").email("pooja@gmail.com").address("Kochi").phone(9834892388L).build(),
//				Student.builder().name("Amit Kumar").email("amit@gmail.com").address("Patna").phone(9834892389L).build(),
//				Student.builder().name("Kavita Joshi").email("kavita@gmail.com").address("Pune").phone(9834892390L).build(),
//				Student.builder().name("Siddharth Jain").email("siddharth@gmail.com").address("Jaipur").phone(9834892391L).build(),
//				Student.builder().name("Ananya Roy").email("ananya@gmail.com").address("Hyderabad").phone(9834892392L).build(),
//				Student.builder().name("Karan Malhotra").email("karan@gmail.com").address("Chandigarh").phone(9834892393L).build(),
//				Student.builder().name("Meera Iyer").email("meera@gmail.com").address("Chennai").phone(9834892394L).build(),
//				Student.builder().name("Arjun Reddy").email("arjun@gmail.com").address("Hyderabad").phone(9834892395L).build(),
//				Student.builder().name("Divya Menon").email("divya@gmail.com").address("Thiruvananthapuram").phone(9834892396L).build(),
//				Student.builder().name("Nikhil Tiwari").email("nikhil@gmail.com").address("Lucknow").phone(9834892397L).build(),
//				Student.builder().name("Riya Kapoor").email("riya@gmail.com").address("New Delhi").phone(9834892398L).build(),
//				Student.builder().name("Varun Kulkarni").email("varun@gmail.com").address("Nagpur").phone(9834892399L).build(),
//				Student.builder().name("Swati Mishra").email("swati@gmail.com").address("Bhopal").phone(9834892400L).build()
//		);

//		studentRepository.saveAll(students);


//		List<Student> students1 = studentRepository.findByEmail("ankit@gmail.com");
//		for(Student s: students1){
//			System.out.println(s.getId()+ "  " + s.getName());
//		}



		// Pageable
		Pageable pageable = PageRequest.of(0,50);
        Page<Student> studentPage = studentRepository.findAll(pageable);
//		studentPage.getContent().forEach(System.out::println);


		//Sorting Pageable
		Sort sort = Sort.by("name").ascending().and(Sort.by("id").descending());
		List<Student> students = studentRepository.findAll(sort);
		students.forEach(System.out::println);

	}
}

package com.example.demo;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.example.demo.student.Student;
import com.example.demo.student.StudentRepository;

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
	}

	@Bean
	CommandLineRunner seedStudents(StudentRepository repository) {
		return args -> {
			if (repository.count() == 0) {
				repository.save(new Student("STU-1001", "Ava", "Patel", "ava.patel@example.edu", "Computer Science", 2, 3.78));
				repository.save(new Student("STU-1002", "Liam", "Nguyen", "liam.nguyen@example.edu", "Business", 1, 3.45));
				repository.save(new Student("STU-1003", "Noah", "Garcia", "noah.garcia@example.edu", "Engineering", 3, 3.92));
				repository.save(new Student("STU-1004", "Mia", "Johnson", "mia.johnson@example.edu", "Design", 4, 3.61));
			}
		};
	}

}

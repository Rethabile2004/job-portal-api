package com.backend.jobportal;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing(auditorAwareRef = "auditorAwareImp")
public class JobportalApplication {
	static void main(String[] args) {
		SpringApplication.run(JobportalApplication.class, args);
	}
}

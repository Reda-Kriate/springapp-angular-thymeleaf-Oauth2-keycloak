package org.example.customerthymeleafapp;

import org.example.customerthymeleafapp.entities.Customer;
import org.example.customerthymeleafapp.repository.CustomerRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class CustomerThymeleafAppApplication {

	public static void main(String[] args) {
		SpringApplication.run(CustomerThymeleafAppApplication.class, args);
	}

	@Bean
	CommandLineRunner commandLineRunner(CustomerRepository customerRepository) {
		return args -> {
				customerRepository.save(Customer.builder().name("Reda").email("reda@gmail.com").build());
				customerRepository.save(Customer.builder().name("abdo").email("abdo@gmail.com").build());
				customerRepository.save(Customer.builder().name("yassine").email("yassine@gmail.com").build());
		};
	}
}


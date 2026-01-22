package com.vishal.helm;

import com.vishal.helm.dto.Customer;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@SpringBootApplication
@RestController
@RequestMapping("/customers")
public class HelmK8sDemoApplication {

	@GetMapping
	public List<Customer> getCustomers(){
		// payment api
		return Stream.of(
				new Customer(101, "Vishal", "vishal@gmail.com","Male"),
				new Customer(102, "Babita", "babita@gmail.com","Female"),
				new Customer(103, "Gaurav", "gaurav@gmail.com","Male"),
				new Customer(104, "Anjali", "anjali@gmail.com","Female"),
				new Customer(105, "Vicky", "vicky@gmail.com","Male")
		).collect(Collectors.toList());
	}
	public static void main(String[] args) {
		SpringApplication.run(HelmK8sDemoApplication.class, args);
	}

}

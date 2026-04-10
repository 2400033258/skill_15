package com.klu;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.klu.entity.User;
import com.klu.repository.UserRepository;

@SpringBootApplication
public class JwtApplication {

	public static void main(String[] args) {
		SpringApplication.run(JwtApplication.class, args);
	}
	@Bean
	CommandLineRunner run(UserRepository repo, PasswordEncoder encoder) {
	    return args -> {
	    	  repo.save(new User(null, "admin", encoder.encode("1234"), "ADMIN"));
	          repo.save(new User(null, "emp", encoder.encode("1234"), "EMPLOYEE"));
	      };
	}

}

package com.example;

import com.example.models.ERole;
import com.example.models.RoleEntity;
import com.example.models.UserEntity;
import com.example.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Set;

@SpringBootApplication
public class SpringSecurityJwtApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringSecurityJwtApplication.class, args);
	}


	@Autowired
	UserRepository userRepository;

	@Autowired
	PasswordEncoder passwordEncoder;

	@Bean
	CommandLineRunner init(){
		return args -> {
			UserEntity user = UserEntity.builder()
					.email("lauti@gmail.com")
					.username("lauti")
					.password(passwordEncoder.encode("1234"))
					.roles(Set.of(RoleEntity.builder().name(ERole.valueOf(ERole.ADMIN.name())).build()))
					.build();

			userRepository.save(user);

			UserEntity user1 = UserEntity.builder()
					.email("messi@gmail.com")
					.username("messi")
					.password(passwordEncoder.encode("1234"))
					.roles(Set.of(RoleEntity.builder().name(ERole.valueOf(ERole.USER.name())).build()))
					.build();
			userRepository.save(user1);

			UserEntity user2 = UserEntity.builder()
					.email("ivan@gmail.com")
					.username("ivan")
					.password(passwordEncoder.encode("1234"))
					.roles(Set.of(RoleEntity.builder().name(ERole.valueOf(ERole.INVITED.name())).build()))
					.build();

			userRepository.save(user2);

		};
	}
}

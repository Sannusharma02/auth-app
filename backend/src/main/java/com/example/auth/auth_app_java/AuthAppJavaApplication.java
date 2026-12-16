package com.example.auth.auth_app_java;

import com.example.auth.auth_app_java.auth.config.AppConstants;
import com.example.auth.auth_app_java.auth.entities.Role;
import com.example.auth.auth_app_java.auth.repositories.RoleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.UUID;

@SpringBootApplication
public class AuthAppJavaApplication implements CommandLineRunner {

	@Autowired
	private RoleRepository roleRepository;


	public static void main(String[] args) {

		SpringApplication.run(AuthAppJavaApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		roleRepository.findByName("ROLE_" + AppConstants.ADMIN_ROLE).ifPresentOrElse(role -> {
			System.out.println("Role found: " + role.getName());
		}, () -> {
			Role role = new Role();
			role.setName("ROLE_" + AppConstants.ADMIN_ROLE);
			role.setId(UUID.randomUUID());
			roleRepository.save(role);
			System.out.println("Role created: " + role.getName());
		});

		roleRepository.findByName("ROLE_" + AppConstants.GUEST_ROLE).ifPresentOrElse(role -> {
			System.out.println("Role found: " + role.getName());
		}, () -> {
			Role role = new Role();
			role.setName("ROLE_" + AppConstants.GUEST_ROLE);
			role.setId(UUID.randomUUID());
			roleRepository.save(role);
			System.out.println("Role created: " + role.getName());
		});
	}

	//

}

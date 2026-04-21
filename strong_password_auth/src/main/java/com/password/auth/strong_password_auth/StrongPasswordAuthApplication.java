package com.password.auth.strong_password_auth;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;

@SpringBootApplication(exclude = { DataSourceAutoConfiguration.class })
public class StrongPasswordAuthApplication {

	public static void main(String[] args) {
		SpringApplication.run(StrongPasswordAuthApplication.class, args);
	}

}

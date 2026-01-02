package com.nexusmart.in;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class NexusMartApplication {

	public static void main(String[] args) {
		SpringApplication.run(NexusMartApplication.class, args);
	}

}

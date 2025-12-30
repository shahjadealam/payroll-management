package com.mashreq.payrollmanagement;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class PayrollmanagementApplication {

	public static void main(String[] args) {
		SpringApplication.run(PayrollmanagementApplication.class, args);
	}

}

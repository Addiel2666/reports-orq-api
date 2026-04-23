package com.bancoppel.report;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableJpaRepositories(basePackages = "com.bancoppel.report.repository")
@EntityScan(basePackages = "com.bancoppel.report.model")
@EnableScheduling
public class ReportsOrqApiApplication {

	public static void main(String[] args) {
		SpringApplication.run(ReportsOrqApiApplication.class, args);
	}

}

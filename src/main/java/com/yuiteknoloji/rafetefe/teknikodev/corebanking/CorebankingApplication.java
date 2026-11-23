package com.yuiteknoloji.rafetefe.teknikodev.corebanking;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class CorebankingApplication {

	private static final Logger LOG = LoggerFactory.getLogger(CorebankingApplication.class);

	public static void main(String[] args) {
		SpringApplication.run(CorebankingApplication.class, args);
	}
}


package com.sandeepcsdev.userscoreproducer;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling

@ComponentScan(basePackages = {
		"com.sandeepcsdev.kafka",
		"com.sandeepcsdev.userscoreproducer"
})

public class UserGameScoreProducerApplication {
	public static void main(String[] args) throws InterruptedException {
		System.out.println("UserGameService");
		SpringApplication.run(UserGameScoreProducerApplication.class, args);
		Thread.currentThread().join();

	}
}

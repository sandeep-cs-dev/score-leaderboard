package com.sandeepcsdev.userscoredbupdate;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication

@ComponentScan(basePackages = {
		"com.sandeepcsdev.kafka",
		"com.sandeepcsdev.userscoredbupdate"
})
public class UserScoreDBUpdateApplication {
	public static void main(String[] args) throws InterruptedException {
		SpringApplication.run(UserScoreDBUpdateApplication.class, args);
		Thread.currentThread().join();
	}

}

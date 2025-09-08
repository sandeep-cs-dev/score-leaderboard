package com.sandeepcsdev.userscoreproducer;
import lombok.extern.slf4j.Slf4j;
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
@Slf4j
public class UserGameScoreProducerApplication {
	public static void main(String[] args) throws InterruptedException {
		log.info("UserGameScore Producer Service");
		SpringApplication.run(UserGameScoreProducerApplication.class, args);
		Thread.currentThread().join();
	}
}

package com.sandeepcsdev.leaderboard;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.scheduling.annotation.EnableScheduling;
@SpringBootApplication
@EnableScheduling
@ComponentScan(basePackages = {
		"com.sandeepcsdev.rediscore.services",
		"com.sandeepcsdev.leaderboard"
})

public class LeaderboardApplication {
	public static void main(String[] args) {
		SpringApplication.run(LeaderboardApplication.class, args);
	}
}

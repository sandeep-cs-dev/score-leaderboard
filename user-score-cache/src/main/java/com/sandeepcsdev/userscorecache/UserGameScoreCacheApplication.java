package com.sandeepcsdev.userscorecache;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = {
         "com.sandeepcsdev.kafka",
         "com.sandeepcsdev.rediscore",
         "com.sandeepcsdev.userscorecache"
})
public class UserGameScoreCacheApplication {
    public static void main(String[] args) throws InterruptedException {
       SpringApplication.run(UserGameScoreCacheApplication.class,args);
       Thread.currentThread().join();
    }
}
package com.sandeepcsdev.userscoreconsumer;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = {
        "com.sandeepcsdev.rediscore",
        "com.sandeepcsdev.userscoreconsumer"
})
public class UserScoreCacheApplication {
    public static void main(String[] args) throws InterruptedException {
       SpringApplication.run(UserScoreCacheApplication.class,args);
       Thread.currentThread().join();
    }
}
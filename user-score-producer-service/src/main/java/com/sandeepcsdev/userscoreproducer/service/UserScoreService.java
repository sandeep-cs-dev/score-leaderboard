package com.sandeepcsdev.userscoreproducer.service;
import com.sandeepcsdev.kafka.config.GenericKafkaProducer;
import com.sandeepcsdev.userscoreproducer.dto.UserScoreDto;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.Random;
import java.util.UUID;

@Service
@Slf4j
public class UserScoreService {
    private final GenericKafkaProducer userScoreProducer;
    @Autowired
    public UserScoreService (GenericKafkaProducer genericKafkaProducer) {
        this.userScoreProducer = genericKafkaProducer;
    }
    public void publishUserScore() {
        String userScoreTopic = "user_score";
        UserScoreDto userScoreDto = buildUserScore();
        //publish to kafka "game_score" topic
        log.info("publishing score to kafka");
        userScoreProducer.sendMessage(userScoreTopic,userScoreDto);
    }
    private UserScoreDto buildUserScore() {
        Random random = new Random();
//        return new UserScoreDto(random.nextInt(100) + 1,
//                random.nextLong(1000_000) + 1,
//                LocalDateTime.now(),
//                UUID.randomUUID().toString()
//        );

        return new UserScoreDto(random.nextInt(100) + 1,
                random.nextLong(100) + 1,
                LocalDateTime.now(),
                UUID.randomUUID().toString()
        );
    }
}
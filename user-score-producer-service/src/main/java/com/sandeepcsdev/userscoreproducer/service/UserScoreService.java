package com.sandeepcsdev.userscoreproducer.service;
import com.sandeepcsdev.kafka.config.GenericKafkaProducer;
import com.sandeepcsdev.userscoreproducer.dto.GameScoreDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Random;
@Slf4j
@Service
@RequiredArgsConstructor
public class UserScoreService {

    private final GenericKafkaProducer userScoreProducer;
    public void publishGameScore() {
        String gameScoreTopic = "game_score";
        GameScoreDto gameScoreDto = buildGameScore();
        //publish to kafka "game_score" topic
        userScoreProducer.sendMessage(gameScoreTopic,gameScoreDto);

    }
    private GameScoreDto buildGameScore() {
        Random random = new Random();
        return new GameScoreDto(random.nextInt(100) + 1,
                random.nextLong(1000_000) + 1,
                LocalDateTime.now());
    }
}
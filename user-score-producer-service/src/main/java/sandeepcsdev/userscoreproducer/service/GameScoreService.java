package sandeepcsdev.gamescoreproducer.service;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import sandeepcsdev.gamescoreproducer.configuration.ConfigProperties;
import sandeepcsdev.gamescoreproducer.dto.GameScoreDto;

import java.time.LocalDateTime;
import java.util.Random;
@Slf4j
@Service
@RequiredArgsConstructor
public class GameScoreService {
    private final ConfigProperties configProperties;
    private final GameScoreKafkaProducer gameScoreKafkaProducer;
    public void publishGameScore() {
        String gameScoreTopic = configProperties.getGameScoreTopic(); //"game_score" topic
        GameScoreDto gameScoreDto = buildGameScore();
        //publish to kafka "game_score" topic
        gameScoreKafkaProducer.send(gameScoreTopic,gameScoreDto);

    }
    private GameScoreDto buildGameScore() {
        Random random = new Random();
        return new GameScoreDto(random.nextInt(100) + 1,
                random.nextLong(1000_000) + 1,
                LocalDateTime.now());
    }
}
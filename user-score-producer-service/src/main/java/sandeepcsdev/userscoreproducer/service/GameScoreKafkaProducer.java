package sandeepcsdev.gamescoreproducer.service;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import sandeepcsdev.gamescoreproducer.dto.GameScoreDto;

@Service
@Slf4j
public class GameScoreKafkaProducer {
    private final KafkaTemplate<String, GameScoreDto> kafkaTemplate;
    public GameScoreKafkaProducer (KafkaTemplate<String, GameScoreDto> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }
    public void send (String gameScoreTopic, GameScoreDto gameScore) {
        log.info("game score of user - {} was published to kafka topic: {}", gameScore, gameScoreTopic);
        kafkaTemplate.send(gameScoreTopic, gameScore.userId().toString(), gameScore);
     }
}

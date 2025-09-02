package sandeepcsdev.userscoredbupdate.service;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;
import sandeepcsdev.userscoredbupdate.dto.GameScoreDto;

@Slf4j
@Component
@AllArgsConstructor
public class GameScoreKafkaConsumer {
    private ProcessGameScore processGameScore;

    @KafkaListener(topics = "topic-game-score", groupId = "group-game-score")
    void gameScoreListener(@Payload GameScoreDto message,
                           Acknowledgment acknowledgment,
                           @Header(KafkaHeaders.RECEIVED_PARTITION) int partition,
                           @Header(KafkaHeaders.OFFSET) int offset) {
        log.debug("Received message [{}] from", message);
        processGameScore.saveGameScoreToDB(message, acknowledgment);
    }
}


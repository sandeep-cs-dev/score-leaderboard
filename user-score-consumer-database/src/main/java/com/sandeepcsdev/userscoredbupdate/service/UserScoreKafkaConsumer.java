package com.sandeepcsdev.userscoredbupdate.service;
import com.fasterxml.jackson.core.JsonProcessingException;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.stereotype.Component;
import com.sandeepcsdev.userscoredbupdate.dto.UserGameScoreDto;
import com.sandeepcsdev.userscoredbupdate.dto.UserGameScoreMapper;

import java.util.Map;

@Slf4j
@Component
@AllArgsConstructor
public class UserScoreKafkaConsumer {
    private ProcessUserGameScore processGameScore;

    @KafkaListener(topics = "user_score", groupId = "user_score_db_group",containerFactory = "kafkaListenerContainerFactoryManualAck")
    void gameScoreListener(ConsumerRecord<String,Object> userScoreRecord,
                           Acknowledgment acknowledgment) throws JsonProcessingException {

        Object value = userScoreRecord.value();
        if (value instanceof Map<?, ?> raw) {
            System.out.println(raw);
            UserGameScoreDto userGameScore = UserGameScoreMapper.toObj(raw);
            log.info("user Score :{}",userGameScore);
            processGameScore.saveGameScoreToDB(userGameScore, acknowledgment);
        }

    }
}


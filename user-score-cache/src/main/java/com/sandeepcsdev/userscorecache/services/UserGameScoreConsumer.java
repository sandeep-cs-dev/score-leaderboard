package com.sandeepcsdev.userscorecache.services;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.sandeepcsdev.userscorecache.dto.UserGameScoreDto;
import com.sandeepcsdev.userscorecache.dto.UserGameScoreMapper;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
@Slf4j
public class UserGameScoreConsumer {
    private UserGameScoreUpdate userScoreUpdateService;
    @Autowired
    UserGameScoreConsumer(UserGameScoreUpdate userScoreUpdateService) {

        this.userScoreUpdateService =userScoreUpdateService;
    }
    @KafkaListener(topics = "user_score", groupId = "user_score_cache_group",containerFactory = "kafkaListenerContainerFactoryManualAck")
    public void consume (ConsumerRecord<String,Object> userScoreRecord, Acknowledgment acknowledgment) throws JsonProcessingException {
           Object value = userScoreRecord.value();
        System.out.println("heellllllllll");
            if (value instanceof Map<?, ?> raw) {
                System.out.println(raw);
                UserGameScoreDto userGameScore = UserGameScoreMapper.toObj(raw);
                log.info("user Score :{}", userGameScore);
                userScoreUpdateService.updateUserScore(userGameScore);
                acknowledgment.acknowledge();
            }
    }
}

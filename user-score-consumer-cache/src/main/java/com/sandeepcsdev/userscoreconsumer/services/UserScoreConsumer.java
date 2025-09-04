package com.sandeepcsdev.userscoreconsumer.services;

import com.sandeepcsdev.userscoreconsumer.dto.UserScoreDto;
import com.sandeepcsdev.userscoreconsumer.dto.UserScoreMapper;
import lombok.SneakyThrows;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class UserScoreConsumer {

    private  UserScoreUpdate userScoreUpdate;
    @Autowired
    UserScoreConsumer(UserScoreUpdate userScoreUpdate) {
        this.userScoreUpdate =userScoreUpdate;
    }

    @SneakyThrows
    @KafkaListener(topics = "user_score", groupId = "user_score_group")
    public void consume (ConsumerRecord<String,String> userScoreRecord) throws RuntimeException {

        UserScoreDto userScore = UserScoreMapper.jsonStringToObt(userScoreRecord.value());
        System.out.println(userScore);
        userScoreUpdate.updateUserScore(userScore);
    }
}

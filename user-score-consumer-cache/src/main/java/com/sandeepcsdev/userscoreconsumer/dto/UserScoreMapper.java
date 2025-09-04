package com.sandeepcsdev.userscoreconsumer.dto;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

public class UserScoreMapper {

    private static  final ObjectMapper mapper = new ObjectMapper();
    static  {
        mapper.registerModule(new JavaTimeModule());
    }

    public static UserScoreDto jsonStringToObt(String userScore) throws JsonProcessingException {
          return mapper.readValue(userScore,UserScoreDto.class);
    }
}

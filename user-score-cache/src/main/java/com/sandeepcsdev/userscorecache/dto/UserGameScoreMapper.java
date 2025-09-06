package com.sandeepcsdev.userscorecache.dto;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import java.util.Map;

public class UserGameScoreMapper {

    private static  final ObjectMapper mapper = new ObjectMapper();
    static  {
        mapper.registerModule(new JavaTimeModule());
    }

    public static UserGameScoreDto jsonStringToObt(String userScore) throws JsonProcessingException {
          return mapper.readValue(userScore, UserGameScoreDto.class);
    }

    public static UserGameScoreDto toObj(Map<?,?> value) throws JsonProcessingException {
        return mapper.convertValue(value, UserGameScoreDto.class);
    }
}

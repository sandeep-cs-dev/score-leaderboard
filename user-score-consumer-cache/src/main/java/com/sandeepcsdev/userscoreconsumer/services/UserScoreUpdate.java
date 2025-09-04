package com.sandeepcsdev.userscoreconsumer.services;

import com.sandeepcsdev.userscoreconsumer.dto.UserScoreDto;
import com.sandeepcsdev.rediscore.services.RedisCacheService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserScoreUpdate {

    private RedisCacheService redisCacheService;
    private  String LEADER_BOARD = "leaderboard_1";
    @Autowired
    public UserScoreUpdate(RedisCacheService redisCacheService) {
        this.redisCacheService = redisCacheService;
    }

    public void updateUserScore(UserScoreDto userScoreDto){
        redisCacheService.zIncBy(LEADER_BOARD,String.valueOf(userScoreDto.userId()),userScoreDto.score());
    }
}

package com.sandeepcsdev.userscorecache.services;

import com.sandeepcsdev.userscorecache.dto.UserGameScoreDto;
import com.sandeepcsdev.rediscore.services.RedisCacheService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserGameScoreUpdate {

    private RedisCacheService redisCacheService;
    private  String LEADER_BOARD = "leaderboard_1";
    @Autowired
    public UserGameScoreUpdate(RedisCacheService redisCacheService) {
        this.redisCacheService = redisCacheService;
    }

    public void updateUserScore(UserGameScoreDto userScoreDto){
        redisCacheService.zIncBy(LEADER_BOARD,String.valueOf(userScoreDto.userId()),userScoreDto.score());
    }
}

package com.sandeepcsdev.userscorecache.services;

import com.sandeepcsdev.rediscore.services.RedisCacheService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserLeaderboardService {
    private  RedisCacheService redisCacheService;
    private  String LEADER_BOARD = "leaderboard_1";
    @Autowired
    UserLeaderboardService ( RedisCacheService redisCacheService) {
        this.redisCacheService =redisCacheService;
    }
    public void addUserScore(String userId,double score) {
         redisCacheService.zIncBy(LEADER_BOARD,userId,score);
    }
}

package com.sandeepcsdev.leaderboard.services;

import com.sandeepcsdev.leaderboard.dto.RedisSortedSetEntry;
import com.sandeepcsdev.rediscore.services.RedisCacheService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.ZSetOperations;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
@Service
@Slf4j
public class LeaderBoardService {
    private RedisCacheService redisCacheService;
    private  String LEADER_BOARD = "leaderboard_1";

    @Autowired
    public LeaderBoardService (RedisCacheService redisCacheService) {
        this.redisCacheService = redisCacheService;
    }

     public void generateLeaderBoard () {

         Set<ZSetOperations.TypedTuple<String>> leaderboardEntries = redisCacheService.getTopKeys(LEADER_BOARD,10);
          final List<RedisSortedSetEntry> leaderboard = new ArrayList<>();
          if(leaderboardEntries!=null){
              for (ZSetOperations.TypedTuple<String> userIdAndScore:leaderboardEntries){
                  leaderboard.add(new RedisSortedSetEntry(userIdAndScore.getValue(),userIdAndScore.getScore()));
              }
           }
           log.info("=======Leaderboard==========");
            leaderboard.forEach(userIdAndScore -> {
                log.info("userId: {}, score: {}",userIdAndScore.key(),userIdAndScore.value());
            });
           log.info("============================");
          }
}

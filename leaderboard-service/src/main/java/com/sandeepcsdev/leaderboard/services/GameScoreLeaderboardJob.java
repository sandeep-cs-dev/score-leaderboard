package com.sandeepcsdev.leaderboard.services;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
@Component
public class GameScoreLeaderboardJob {
    private LeaderBoardService leaderBoardService;
    @Autowired
     public  GameScoreLeaderboardJob( LeaderBoardService leaderBoardService){
       this.leaderBoardService = leaderBoardService;
     }
    @Scheduled(fixedDelay = 10000)
    public void leaderBoard() {
     leaderBoardService.generateLeaderBoard();
    }
}

package com.sandeepcsdev.userscoreproducer.service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class ScoreUpdateScheduler {

    private UserScoreService gameScoreService;
    @Autowired
    public ScoreUpdateScheduler( UserScoreService gameScoreService){
        this.gameScoreService= gameScoreService;
    }
    @Scheduled(fixedRate = 1000)
    public void randomGameScores() {
        int batchSize = 2000;
        for (int i = 0; i < batchSize; i++) {
            gameScoreService.publishGameScore();
        }
    }
}

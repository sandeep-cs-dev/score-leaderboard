package com.sandeepcsdev.userscoreproducer.service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

@Service
public class ScoreUpdateScheduler {

    private UserScoreService gameScoreService;
    @Autowired
    public ScoreUpdateScheduler( UserScoreService gameScoreService){
        this.gameScoreService= gameScoreService;
    }
    @Scheduled(fixedDelay = 5000)
    public void randomGameScores() {
        int batchSize = 5;
        for (int i = 0; i < batchSize; i++) {
            gameScoreService.publishUserScore();
        }
    }
}

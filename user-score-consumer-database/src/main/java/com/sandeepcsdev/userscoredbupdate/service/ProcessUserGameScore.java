package com.sandeepcsdev.userscoredbupdate.service;
import com.sandeepcsdev.userscoredbupdate.dto.UserGameScoreDto;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.stereotype.Service;
@Service
@AllArgsConstructor
@Slf4j
public class ProcessUserGameScore {
    private final UserGameScoreService gameScoreService;
    @Transactional
    public void saveGameScoreToDB(UserGameScoreDto userScoreDto, Acknowledgment acknowledgment){
        try{
            if (!gameScoreService.ifScoreSaved(userScoreDto)){
                log.info("userGameScore Saved in DB :{}",userScoreDto);
                gameScoreService.saveGameScore(userScoreDto);
            }
            acknowledgment.acknowledge();
            log.info("committed the gameScore");
        } catch (RuntimeException runtimeException){
            log.error("Exception while saving score",runtimeException);
        }
    }
}

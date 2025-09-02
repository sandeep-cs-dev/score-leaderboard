package sandeepcsdev.userscoredbupdate.service;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.stereotype.Service;
import sandeepcsdev.userscoredbupdate.dto.GameScoreDto;

@Service
@AllArgsConstructor
@Slf4j
public class ProcessGameScore {
    private final GameScoreService gameScoreService;
    @Transactional
    public void saveGameScoreToDB(GameScoreDto gameScoreDto, Acknowledgment acknowledgment){
        try{
            gameScoreService.saveGameScore(gameScoreDto);
            acknowledgment.acknowledge();
            log.info("committed the gameScore",gameScoreDto);
        } catch (RuntimeException runtimeException){
            log.error("Exception while saving score",runtimeException);
        }
    }
}

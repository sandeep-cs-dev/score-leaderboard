package sandeepcsdev.userscoredbupdate.service;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import sandeepcsdev.userscoredbupdate.dao.GameScoreRepository;
import sandeepcsdev.userscoredbupdate.dto.GameScoreDto;
import sandeepcsdev.userscoredbupdate.model.GameScore;

@Slf4j
@Service
@RequiredArgsConstructor
public class GameScoreService {
    private GameScoreRepository gameScoreRepository;
    @Autowired
    public GameScoreService(GameScoreRepository gameScoreRepository) {
        this.gameScoreRepository = gameScoreRepository;
    }

    public GameScore saveGameScore (GameScoreDto gameScoreDto) {
        final GameScore gameScore = new GameScore();
        BeanUtils.copyProperties(gameScoreDto, gameScore,"id");
        this.gameScoreRepository.save(gameScore);
        return gameScore;
    }
}
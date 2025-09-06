package com.sandeepcsdev.userscoredbupdate.service;
import com.sandeepcsdev.userscoredbupdate.dto.UserGameScoreDto;
import com.sandeepcsdev.userscoredbupdate.model.UserGameScore;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.sandeepcsdev.userscoredbupdate.repository.UserScoreRepository;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserGameScoreService {
    private UserScoreRepository userScoreRepository;
    @Autowired
    public UserGameScoreService(UserScoreRepository userScoreRepository) {
        this.userScoreRepository = userScoreRepository;
    }

    public UserGameScore saveGameScore (UserGameScoreDto gameScoreDto) {
        final UserGameScore gameScore = new UserGameScore();
        BeanUtils.copyProperties(gameScoreDto, gameScore,"id");
        this.userScoreRepository.save(gameScore);
        return gameScore;
    }

    public boolean ifScoreSaved( UserGameScoreDto userGameScoreDto) {
        return this.userScoreRepository.existsByUserGameScoreKey(userGameScoreDto.userGameScoreKey());
    }

}
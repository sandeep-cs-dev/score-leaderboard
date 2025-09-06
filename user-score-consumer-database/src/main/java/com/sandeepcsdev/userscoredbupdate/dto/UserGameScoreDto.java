package com.sandeepcsdev.userscoredbupdate.dto;

import java.time.LocalDateTime;
import java.util.Objects;
public record UserGameScoreDto(Integer score, Long  userId, LocalDateTime createdAt,String userGameScoreKey) {
    public UserGameScoreDto {
        Objects.requireNonNull(score);
        Objects.requireNonNull(userId);
        Objects.requireNonNull(createdAt);
        Objects.requireNonNull(userGameScoreKey);
    }
}

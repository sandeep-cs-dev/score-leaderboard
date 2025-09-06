package com.sandeepcsdev.userscoreproducer.dto;
import java.time.LocalDateTime;
import java.util.Objects;
public record UserScoreDto(Integer score, Long  userId, LocalDateTime createdAt,String userGameScoreKey) {
    public UserScoreDto {
        Objects.requireNonNull(score);
        Objects.requireNonNull(userId);
        Objects.requireNonNull(createdAt);
        Objects.requireNonNull(userGameScoreKey);
    }
}

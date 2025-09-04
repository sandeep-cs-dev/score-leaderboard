package com.sandeepcsdev.userscoreconsumer.dto;
import java.time.LocalDateTime;
import java.util.Objects;

public record UserScoreDto(Integer score, Long  userId, LocalDateTime createdAt) {
    public UserScoreDto {
        Objects.requireNonNull(score);
        Objects.requireNonNull(userId);
        Objects.requireNonNull(createdAt);
    }
}

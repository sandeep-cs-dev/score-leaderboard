package com.sandeepcsdev.userscoreproducer.dto;
import java.time.LocalDateTime;
import java.util.Objects;
public record GameScoreDto(Integer score, Long  userId, LocalDateTime createdAt) {
    public GameScoreDto {
        Objects.requireNonNull(score);
        Objects.requireNonNull(userId);
        Objects.requireNonNull(createdAt);
    }
}

package com.sandeepcsdev.userscoredbupdate.model;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Column;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import java.time.LocalDateTime;
@Entity(name = "UserGameScore")
@Table(name = "user_game_score")
@Data
public class UserGameScore {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, updatable = false,name = "user_id")
    private Long userId;
    @Column(nullable = false)
    private  Integer score;
    @CreationTimestamp
    @Column(nullable = false,name = "created_at")
    private LocalDateTime createdAt;
    @Column(nullable = false,name = "user_game_score_key")
    private  String userGameScoreKey;
}
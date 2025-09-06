package com.sandeepcsdev.userscoredbupdate.repository;
import com.sandeepcsdev.userscoredbupdate.model.UserGameScore;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserScoreRepository  extends JpaRepository<UserGameScore,Long> {

    boolean existsByUserGameScoreKey(String userGameScorekey);
}


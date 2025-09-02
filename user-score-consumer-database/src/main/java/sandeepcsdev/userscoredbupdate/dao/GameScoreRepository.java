package sandeepcsdev.userscoredbupdate.dao;
import org.springframework.data.jpa.repository.JpaRepository;
import sandeepcsdev.userscoredbupdate.model.GameScore;

public interface GameScoreRepository  extends JpaRepository<GameScore,Long> { }


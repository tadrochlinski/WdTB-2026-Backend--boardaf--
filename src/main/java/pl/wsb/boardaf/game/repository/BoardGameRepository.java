package pl.wsb.boardaf.game.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.boardaf.game.entity.BoardGame;

public interface BoardGameRepository extends JpaRepository<BoardGame, Long> {
}
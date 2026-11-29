package pl.wsb.boardaf.rental.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import pl.wsb.boardaf.rental.entity.Rental;

public interface RentalRepository extends JpaRepository<Rental, Long> {

    List<Rental> findByBoardGame_Title(String title);

@Query("""
            select g.title as title, count(r) as rentalCount
            from Rental r join r.boardGame g
            group by g.id, g.title
            order by count(r) desc, g.title asc
            """)
    List<GameRentalCount> findGameRentalRanking();
}

package pl.wsb.boardaf.rental.repository;

import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.jdbc.Sql;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.tuple;

@DataJpaTest
class P3RentalRepositoryTest {

    @Autowired
    private RentalRepository rentals;

    @Test
    @Sql("/sql/p3.sql")
    @DisplayName("P3 Ranking najczesciej wypozyczanych gier")
    void findsGameRentalRanking() {
        List<GameRentalCount> found = rentals.findGameRentalRanking();

        assertThat(found)
                .extracting(
                        GameRentalCount::getTitle,
                        GameRentalCount::getRentalCount)
                .containsExactly(
                        tuple("Catan", 3L),
                        tuple("Dixit", 2L),
                        tuple("Carcassonne", 1L));
    }
}

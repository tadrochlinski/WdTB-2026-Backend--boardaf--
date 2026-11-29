package pl.wsb.boardaf.reservation.repository;

import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.jdbc.Sql;
import pl.wsb.boardaf.reservation.entity.Reservation;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P1ReservationRepositoryTest {

    @Autowired
    private ReservationRepository reservations;

    @Test
    @Sql("/sql/p1.sql")
    @DisplayName("P1 Rezerwacje klienta wedlug numeru, od najnowszej")
    void findsReservationsByCustomerNumber() {
        List<Reservation> found = reservations
                .findByCustomerProfile_CustomerNumberOrderByReservedOnDesc("CUS-001");

        assertThat(found)
                .extracting(Reservation::getReservationCode)
                .containsExactly("RES-004", "RES-001");
    }
}
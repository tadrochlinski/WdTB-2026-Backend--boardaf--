package pl.wsb.boardaf.reservation.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.boardaf.reservation.entity.Reservation;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {

    List<Reservation> findByCustomerProfile_CustomerNumberOrderByReservedOnDesc(
            String customerNumber);
}
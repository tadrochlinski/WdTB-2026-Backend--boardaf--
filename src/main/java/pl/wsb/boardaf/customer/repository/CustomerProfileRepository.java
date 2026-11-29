package pl.wsb.boardaf.customer.repository;

import java.time.LocalDate;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import pl.wsb.boardaf.customer.entity.CustomerProfile;

public interface CustomerProfileRepository extends JpaRepository<CustomerProfile, Long> {

    @Query("""
            select distinct c
            from Rental r join r.customerProfile c
            where r.rentedOn between :fromDate and :toDate
            """)
    List<CustomerProfile> findCustomersRentingBetween(
            @Param("fromDate") LocalDate fromDate,
            @Param("toDate") LocalDate toDate);
}
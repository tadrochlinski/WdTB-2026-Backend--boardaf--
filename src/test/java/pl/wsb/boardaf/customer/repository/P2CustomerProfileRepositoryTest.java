package pl.wsb.boardaf.customer.repository;

import java.time.LocalDate;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.jdbc.Sql;
import pl.wsb.boardaf.customer.entity.CustomerProfile;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P2CustomerProfileRepositoryTest {

    @Autowired
    private CustomerProfileRepository customers;

    @Test
    @Sql("/sql/p2.sql")
    @DisplayName("P2 Klienci wypozyczajacy gry w podanym okresie, bez duplikatow")
    void findsDistinctCustomersRentingBetweenDates() {
        List<CustomerProfile> found = customers.findCustomersRentingBetween(
                LocalDate.of(2026, 11, 10),
                LocalDate.of(2026, 11, 12));

        assertThat(found)
                .extracting(CustomerProfile::getCustomerNumber)
                .containsExactlyInAnyOrder("CUS-001", "CUS-003");
    }
}
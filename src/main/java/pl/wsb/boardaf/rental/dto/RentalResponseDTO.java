package pl.wsb.boardaf.rental.dto;

import java.time.LocalDate;
import pl.wsb.boardaf.rental.entity.Rental;

public class RentalResponseDTO {

    private final Long id;
    private final String rentalCode;
    private final Long boardGameId;
    private final String gameTitle;
    private final Long customerId;
    private final String customerNumber;
    private final LocalDate rentedOn;
    private final LocalDate dueOn;
    private final Boolean returned;

    public RentalResponseDTO(
            Long id,
            String rentalCode,
            Long boardGameId,
            String gameTitle,
            Long customerId,
            String customerNumber,
            LocalDate rentedOn,
            LocalDate dueOn,
            Boolean returned) {

        this.id = id;
        this.rentalCode = rentalCode;
        this.boardGameId = boardGameId;
        this.gameTitle = gameTitle;
        this.customerId = customerId;
        this.customerNumber = customerNumber;
        this.rentedOn = rentedOn;
        this.dueOn = dueOn;
        this.returned = returned;
    }

    public static RentalResponseDTO from(Rental rental) {
        return new RentalResponseDTO(
                rental.getId(),
                rental.getRentalCode(),
                rental.getBoardGame().getId(),
                rental.getBoardGame().getTitle(),
                rental.getCustomerProfile().getId(),
                rental.getCustomerProfile().getCustomerNumber(),
                rental.getRentedOn(),
                rental.getDueOn(),
                rental.getReturned()
        );
    }

    public Long getId() { return id; }
    public String getRentalCode() { return rentalCode; }
    public Long getBoardGameId() { return boardGameId; }
    public String getGameTitle() { return gameTitle; }
    public Long getCustomerId() { return customerId; }
    public String getCustomerNumber() { return customerNumber; }
    public LocalDate getRentedOn() { return rentedOn; }
    public LocalDate getDueOn() { return dueOn; }
    public Boolean getReturned() { return returned; }
}

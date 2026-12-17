package pl.wsb.boardaf.rental.application;

import java.util.List;
import pl.wsb.boardaf.rental.dto.GameRentalRankingResponseDTO;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import pl.wsb.boardaf.rental.repository.RentalRepository;
import pl.wsb.boardaf.rental.entity.Rental;
import pl.wsb.boardaf.rental.entity.RentalContact;
import pl.wsb.boardaf.rental.dto.RentalResponseDTO;
import pl.wsb.boardaf.rental.dto.NewRentalRequestDTO;

import pl.wsb.boardaf.game.entity.BoardGame;
import pl.wsb.boardaf.game.repository.BoardGameRepository;

import pl.wsb.boardaf.customer.entity.CustomerProfile;
import pl.wsb.boardaf.customer.repository.CustomerProfileRepository;

@Service
@Transactional(readOnly = true)
public class RentalService {

    private final RentalRepository rentals;
    private final BoardGameRepository games;
    private final CustomerProfileRepository customers;

    public RentalService(
            RentalRepository rentals,
            BoardGameRepository games,
            CustomerProfileRepository customers) {

        this.rentals = rentals;
        this.games = games;
        this.customers = customers;
    }

    public List<RentalResponseDTO> all() {
        return rentals.findAll()
                .stream()
                .map(RentalResponseDTO::from)
                .toList();
    }

    public RentalResponseDTO byId(Long id) {
        return RentalResponseDTO.from(find(id));
    }

    private Rental find(Long id) {
        return rentals.findById(id)
                .orElseThrow(() ->
                        new RentalNotFoundException("Rental", id));
    }

    public List<GameRentalRankingResponseDTO> ranking() {
        return rentals.findGameRentalRanking()
                .stream()
                .map(GameRentalRankingResponseDTO::from)
                .toList();
    }

    public List<RentalResponseDTO> search(String title) {
        return rentals.findByBoardGame_Title(title)
                .stream()
                .map(RentalResponseDTO::from)
                .toList();
    }

    @Transactional
    public RentalResponseDTO returnRental(Long id) {
        Rental rental = find(id);

        if (Boolean.TRUE.equals(rental.getReturned())) {
            throw new RentalConflictException(
                    "Rental has already been returned");
        }

        rental.markReturned();

        return RentalResponseDTO.from(rental);
    }

    @Transactional
    public RentalResponseDTO create(NewRentalRequestDTO request) {

        BoardGame game = games.findById(request.getBoardGameId())
                .orElseThrow(() -> new RentalNotFoundException(
                        "Board game", request.getBoardGameId()));

        CustomerProfile customer = customers.findById(request.getCustomerId())
                .orElseThrow(() -> new RentalNotFoundException(
                        "Customer", request.getCustomerId()));

        if (!Boolean.TRUE.equals(game.getAvailable())) {
            throw new RentalConflictException(
                    "Board game is not available");
        }

        if (!Boolean.TRUE.equals(customer.getActive())) {
            throw new RentalConflictException(
                    "Customer profile is not active");
        }

        if (request.getDueOn().isBefore(request.getRentedOn())) {
            throw new RentalConflictException(
                    "Due date cannot be before rental date");
        }

        RentalContact contact = new RentalContact(
                customer.getAccount().getDisplayName(),
                customer.getAccount().getEmail()
        );

        String rentalCode = "RENT-" + UUID.randomUUID();

        Rental rental = new Rental(
                rentalCode,
                game,
                customer,
                request.getRentedOn(),
                request.getDueOn(),
                false,
                contact
        );

        Rental saved = rentals.save(rental);

        return RentalResponseDTO.from(saved);
    }
}

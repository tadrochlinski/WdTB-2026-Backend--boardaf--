package pl.wsb.boardaf.rental.dto;

import pl.wsb.boardaf.rental.repository.GameRentalCount;

public class GameRentalRankingResponseDTO {

    private final String title;
    private final long rentalCount;

    public GameRentalRankingResponseDTO(
            String title,
            long rentalCount) {

        this.title = title;
        this.rentalCount = rentalCount;
    }

    public static GameRentalRankingResponseDTO from(
            GameRentalCount result) {

        return new GameRentalRankingResponseDTO(
                result.getTitle(),
                result.getRentalCount()
        );
    }

    public String getTitle() {
        return title;
    }

    public long getRentalCount() {
        return rentalCount;
    }
}

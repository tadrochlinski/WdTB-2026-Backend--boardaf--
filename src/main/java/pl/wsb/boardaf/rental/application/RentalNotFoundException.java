package pl.wsb.boardaf.rental.application;

public class RentalNotFoundException extends RuntimeException {

    public RentalNotFoundException(String resource, Long id) {
        super(resource + " with ID " + id + " was not found");
    }
}

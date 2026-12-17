package pl.wsb.boardaf.rental.web;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import pl.wsb.boardaf.rental.application.RentalNotFoundException;
import pl.wsb.boardaf.rental.application.RentalConflictException;

@RestControllerAdvice
public class ApiErrors {

    @ExceptionHandler(RentalNotFoundException.class)
    public ProblemDetail notFound(RentalNotFoundException e) {
        return ProblemDetail.forStatusAndDetail(
                HttpStatus.NOT_FOUND,
                e.getMessage()
        );
    }

    @ExceptionHandler(RentalConflictException.class)
    public ProblemDetail conflict(RentalConflictException e) {
        return ProblemDetail.forStatusAndDetail(
                HttpStatus.CONFLICT,
                e.getMessage()
        );
    }
}

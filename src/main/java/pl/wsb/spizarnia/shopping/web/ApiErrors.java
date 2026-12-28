package pl.wsb.spizarnia.shopping.web;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.*;
import pl.wsb.spizarnia.shopping.application.*;

/** Wspólna obsługa błędów API: wyjątek z serwisu → odpowiedź ProblemDetail z właściwym kodem HTTP. */
@RestControllerAdvice
public class ApiErrors {

    // ===== Damian =====

    @ExceptionHandler(HouseholdNotFoundException.class)
    public ProblemDetail householdNotFound(HouseholdNotFoundException exception) {
        return problem(HttpStatus.NOT_FOUND, "Nie znaleziono gospodarstwa", exception.getMessage());
    }

    // ===== Paulina =====

    // ===== Cezary =====

    // ===== wspólne =====

    @ExceptionHandler(ShoppingListItemNotFoundException.class)
    public ProblemDetail itemNotFound(ShoppingListItemNotFoundException exception) {
        return problem(HttpStatus.NOT_FOUND, "Nie znaleziono pozycji", exception.getMessage());
    }

    private static ProblemDetail problem(HttpStatus status, String title, String detail) {
        ProblemDetail problem = ProblemDetail.forStatusAndDetail(status, detail);
        problem.setTitle(title);
        return problem;
    }
}

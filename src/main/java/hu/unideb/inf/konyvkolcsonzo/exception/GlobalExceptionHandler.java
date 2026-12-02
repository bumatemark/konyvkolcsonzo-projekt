package hu.unideb.inf.konyvkolcsonzo.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@RestControllerAdvice(basePackages = "hu.unideb.inf.konyvkolcsonzo.controller")
public class GlobalExceptionHandler {

    // 1. Validációs hibák elkapása (Amiket a DTO-kba írt @NotBlank, @NotNull, stb. vált ki)
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidationExceptions(MethodArgumentNotValidException ex) {
        List<String> errors = new ArrayList<>();

        // Összegyűjtjük az összes hibás mezőt és a hozzájuk tartozó üzeneteket
        for (FieldError error : ex.getBindingResult().getFieldErrors()) {
            errors.add(error.getField() + ": " + error.getDefaultMessage());
        }

        ErrorResponse response = new ErrorResponse(
                LocalDateTime.now(),
                HttpStatus.BAD_REQUEST.value(), // 400-as hiba
                "Validációs hiba történt a bemeneti adatokban!",
                errors
        );
        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }

    // 2. Üzleti logikai hibák elkapása (Amiket mi dobtunk a Service rétegben RuntimeException-ként)
    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<ErrorResponse> handleRuntimeExceptions(RuntimeException ex) {
        ErrorResponse response = new ErrorResponse(
                LocalDateTime.now(),
                HttpStatus.BAD_REQUEST.value(),
                ex.getMessage(), // Pl. "A könyv nem található ezzel az ID-val: 5"
                Collections.emptyList()
        );
        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }
}
package org.example.core.configuration;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.resource.NoResourceFoundException;

import java.util.NoSuchElementException;


@Slf4j
@ControllerAdvice
public class GlobalExceptionHandler {


    @ExceptionHandler(Exception.class)
    public ResponseEntity<Error> handleGeneric(Exception ex) {
        log.error("Unexpected error.", ex);

        return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(new Error(
                        "/errors/undefined",
                        "Unexpected Error",
                        "An unexpected error happened."
                ));
    }



    @ExceptionHandler(NoSuchElementException.class)
    public ResponseEntity<Error> handleEntityNotFound(NoSuchElementException ex) {
        log.error("Entity not found.", ex);

        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(new Error(
                        "/errors/not-found/entity",
                        "Entity not found",
                        ex.getMessage()
                ));
    }

    @ExceptionHandler(NoResourceFoundException.class)
    public ResponseEntity<Error> handleResourceNotFound(NoResourceFoundException ex) {
        log.error("Resource not found.", ex);

        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(new Error(
                        "/errors/not-found/resource",
                        "Resource not found",
                        ex.getMessage()
                ));
    }

    public record Error(
            @JsonProperty(required = true) String type,
            @JsonProperty(required = true) String title,
            @JsonProperty(required = true) String details) {
    }

}

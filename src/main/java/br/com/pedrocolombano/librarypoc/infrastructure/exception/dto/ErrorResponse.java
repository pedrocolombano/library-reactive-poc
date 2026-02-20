package br.com.pedrocolombano.librarypoc.infrastructure.exception.dto;

import org.springframework.http.HttpStatus;

import java.time.OffsetDateTime;

public record ErrorResponse(OffsetDateTime timestamp,
                            String message,
                            int status) {

    public ErrorResponse(String message, HttpStatus httpStatus) {
        this(OffsetDateTime.now(), message, httpStatus.value());
    }

}

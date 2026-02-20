package br.com.pedrocolombano.librarypoc.infrastructure.exception;

import br.com.pedrocolombano.librarypoc.application.exception.NotFoundException;
import br.com.pedrocolombano.librarypoc.infrastructure.exception.dto.ErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import reactor.core.publisher.Mono;

@RestControllerAdvice
public class ControllerExceptionHandler {

    @ResponseStatus(HttpStatus.NOT_FOUND)
    @ExceptionHandler(NotFoundException.class)
    public Mono<ErrorResponse> handleNotFoundException(NotFoundException ex) {
        return Mono.just(new ErrorResponse(ex.getMessage(), HttpStatus.NOT_FOUND));
    }

}

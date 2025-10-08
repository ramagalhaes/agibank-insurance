package br.com.sviluppo.seguros.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class ControllerExceptionHandler {


    @ExceptionHandler(ClientNotFoundException.class)
    public ResponseEntity<StandardError> handleNotFound(ClientNotFoundException e) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new StandardError(HttpStatus.NOT_FOUND.value(), e.getMessage()));
    }

    @ExceptionHandler(ObjectAlreadyExistsException.class)
    public ResponseEntity<StandardError> handleNotFound(ObjectAlreadyExistsException e) {
        return ResponseEntity.status(HttpStatus.CONFLICT).body(new StandardError(HttpStatus.CONFLICT.value(), e.getMessage()));
    }

}

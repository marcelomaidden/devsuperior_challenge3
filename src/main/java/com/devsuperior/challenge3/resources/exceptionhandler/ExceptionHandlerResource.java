package com.devsuperior.challenge3.resources.exceptionhandler;

import com.devsuperior.challenge3.services.exceptions.ClientException;
import com.devsuperior.challenge3.services.exceptions.ClientExceptionEnum;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.ArrayList;
import java.util.List;

import static com.devsuperior.challenge3.services.exceptions.ClientExceptionEnum.CLIENT_VALIDATION_ERROR;
import static com.devsuperior.challenge3.services.exceptions.ClientExceptionEnum.CLIENT_ALREADY_EXISTS;
import static com.devsuperior.challenge3.services.exceptions.ClientExceptionEnum.CLIENT_INVALID_REQUEST;

@ControllerAdvice
public class ExceptionHandlerResource {

    @ExceptionHandler(value = ClientException.class)
    public ResponseEntity<ErrorResponse> handleClientNotFoundException(ClientException ex){
        return buildResponseEntity(ex.getClientExceptionEnum(), ex.getMessage());
    }

    @ExceptionHandler(value = MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleMethodArgumentNotValidException(MethodArgumentNotValidException ex){
        List<String> errors = new ArrayList<>();
        ex.getBindingResult().getAllErrors().forEach((error) -> {
            errors.add(error.getDefaultMessage());
        });

        return buildResponseEntity(CLIENT_VALIDATION_ERROR, errors.stream().toList().toString());
    }

    @ExceptionHandler(value = DataIntegrityViolationException.class)
    public ResponseEntity<ErrorResponse> handleDataIntegrityViolationException(DataIntegrityViolationException ex){
        return buildResponseEntity(CLIENT_ALREADY_EXISTS, null);
    }

    @ExceptionHandler(value = HttpMessageNotReadableException.class)
    public ResponseEntity<ErrorResponse> handleHttpMessageNotReadableException(HttpMessageNotReadableException ex) {
        return buildResponseEntity(CLIENT_INVALID_REQUEST, null);
    }

    private ResponseEntity<ErrorResponse> buildResponseEntity(ClientExceptionEnum clientExceptionEnum, String message){
        String errorMessage = message != null ? message : clientExceptionEnum.getMessage();
        ErrorResponse response = new ErrorResponse(clientExceptionEnum.getCode(), errorMessage);

        return ResponseEntity.status(clientExceptionEnum.getStatus()).body(response);
    }
}

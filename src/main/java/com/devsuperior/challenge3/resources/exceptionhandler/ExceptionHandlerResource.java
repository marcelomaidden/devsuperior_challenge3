package com.devsuperior.challenge3.resources.exceptionhandler;

import com.devsuperior.challenge3.services.exceptions.ClientException;
import com.devsuperior.challenge3.services.exceptions.ClientExceptionEnum;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import static com.devsuperior.challenge3.services.exceptions.ClientExceptionEnum.CLIENT_VALIDATION_ERROR;
import static com.devsuperior.challenge3.services.exceptions.ClientExceptionEnum.CLIENT_ALREADY_EXISTS;

@ControllerAdvice
public class ExceptionHandlerResource {

    @ExceptionHandler(value = ClientException.class)
    public ResponseEntity<ErrorResponse> handleClientNotFoundException(ClientException ex){
        return buildResponseEntity(ex.getClientExceptionEnum());
    }

    @ExceptionHandler(value = MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleMethodArgumentNotValidException(MethodArgumentNotValidException ex){
        return buildResponseEntity(CLIENT_VALIDATION_ERROR);
    }

    @ExceptionHandler(value = DataIntegrityViolationException.class)
    public ResponseEntity<ErrorResponse> handleDataIntegrityViolationException(DataIntegrityViolationException ex){
        return buildResponseEntity(CLIENT_ALREADY_EXISTS);
    }

    private ResponseEntity<ErrorResponse> buildResponseEntity(ClientExceptionEnum clientExceptionEnum){
        ErrorResponse response = new ErrorResponse(clientExceptionEnum.getCode(), clientExceptionEnum.getMessage());

        return ResponseEntity.status(clientExceptionEnum.getStatus()).body(response);
    }
}

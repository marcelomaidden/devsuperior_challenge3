package com.devsuperior.challenge3.services.exceptions;

public class ClientValidationException extends ClientException{
    public ClientValidationException() {
        super(ClientExceptionEnum.CLIENT_VALIDATION_ERROR);
    }
}

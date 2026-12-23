package com.devsuperior.challenge3.services.exceptions;

public class ClientException extends RuntimeException{
    private final ClientExceptionEnum clientExceptionEnum;
    private final String message;

    public ClientException(ClientExceptionEnum clientExceptionEnum, String message) {
        super(clientExceptionEnum.getMessage());

        this.clientExceptionEnum = clientExceptionEnum;
        this.message = message;


    }

    public ClientExceptionEnum getClientExceptionEnum() { return clientExceptionEnum;}

    public String getMessage() { return message; }
}

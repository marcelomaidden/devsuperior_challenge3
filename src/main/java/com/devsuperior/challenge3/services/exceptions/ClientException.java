package com.devsuperior.challenge3.services.exceptions;

public class ClientException extends RuntimeException{
    private final ClientExceptionEnum clientExceptionEnum;

    public ClientException(ClientExceptionEnum clientExceptionEnum) {
        super(clientExceptionEnum.getMessage());

        this.clientExceptionEnum = clientExceptionEnum;

    }

    public ClientExceptionEnum getClientExceptionEnum() { return clientExceptionEnum;}
}

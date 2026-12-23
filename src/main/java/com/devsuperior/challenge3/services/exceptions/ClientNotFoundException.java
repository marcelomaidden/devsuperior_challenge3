package com.devsuperior.challenge3.services.exceptions;

public class ClientNotFoundException extends ClientException{
    public ClientNotFoundException() {
        super(ClientExceptionEnum.CLIENT_NOT_FOUND, "Client not found");
    }
}

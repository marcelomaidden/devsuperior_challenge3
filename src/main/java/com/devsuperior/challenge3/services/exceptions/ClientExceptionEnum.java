package com.devsuperior.challenge3.services.exceptions;

import org.springframework.http.HttpStatus;

public enum ClientExceptionEnum {
    CLIENT_NOT_FOUND("CL1","Client not found", HttpStatus.NOT_FOUND),
    CLIENT_VALIDATION_ERROR("CL2", "Validation error", HttpStatus.UNPROCESSABLE_CONTENT),
    CLIENT_ALREADY_EXISTS("CL3", "Client already exists", HttpStatus.CONFLICT),
    CLIENT_INVALID_REQUEST("CL4", "Field format error", HttpStatus.BAD_REQUEST);

    private final String code;

    private final String message;

    private final HttpStatus status;

    ClientExceptionEnum(String code, String message, HttpStatus status) {
        this.code = code;
        this.message = message;
        this.status = status;
    }

    public String getMessage() {
        return message;
    }

    public HttpStatus getStatus() {
        return status;
    }

    public String getCode() {
        return code;
    }
}

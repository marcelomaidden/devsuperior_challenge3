package com.devsuperior.challenge3.resources.request;

import com.devsuperior.challenge3.services.exceptions.ClientValidationException;

import java.time.LocalDate;
import java.util.Objects;

public record ClientRequest(
        String name,
        String cpf,
        LocalDate birthDate,
        Long children,
        Double income) {

        public ClientRequest {
                try {
                        Objects.requireNonNull(birthDate, "birthDate is required");
                } catch (Exception e) {
                        throw new ClientValidationException(e.getMessage());
                }
        }
}

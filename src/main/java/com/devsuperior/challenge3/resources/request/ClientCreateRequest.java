package com.devsuperior.challenge3.resources.request;

import com.devsuperior.challenge3.services.exceptions.ClientValidationException;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.PositiveOrZero;

import java.time.LocalDate;
import java.util.Objects;

public record ClientCreateRequest(
        @NotBlank String name,
        @NotBlank String cpf,
        @PastOrPresent @JsonProperty("birth_date") LocalDate birthDate,
        @PositiveOrZero Long children,
        @PositiveOrZero Double income) {

        public ClientCreateRequest {
                try {
                        Objects.requireNonNull(cpf, "cpf is required");
                } catch (Exception e) {
                        throw new ClientValidationException();
                }
        }

        public ClientRequest toClientRequest() {
            return new ClientRequest(name, cpf, birthDate, children, income);
        }
}

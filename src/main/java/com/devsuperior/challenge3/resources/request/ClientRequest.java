package com.devsuperior.challenge3.resources.request;

import com.devsuperior.challenge3.services.exceptions.ClientValidationException;
import com.devsuperior.challenge3.services.utils.ValidationUtils;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.PositiveOrZero;
import org.hibernate.validator.constraints.br.CPF;

import java.time.LocalDate;
import java.util.Objects;

public record ClientRequest(
        @NotBlank String name,
        @NotBlank String cpf,
        @PastOrPresent @JsonProperty("birth_date") LocalDate birthDate,
        @PositiveOrZero Long children,
        @PositiveOrZero Double income) {

        public ClientRequest {
                try {
                        Objects.requireNonNull(name, "name is required");
                        Objects.requireNonNull(birthDate, "birthDate is required");
                        Objects.requireNonNull(children, "children is required");
                        Objects.requireNonNull(income, "income is required");
                } catch (Exception e) {
                        throw new ClientValidationException();
                }
        }
}

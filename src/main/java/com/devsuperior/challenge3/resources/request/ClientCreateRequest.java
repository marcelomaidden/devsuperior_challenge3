package com.devsuperior.challenge3.resources.request;

import com.devsuperior.challenge3.services.exceptions.ClientValidationException;
import com.devsuperior.challenge3.services.utils.ValidationUtils;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.PositiveOrZero;
import org.hibernate.validator.constraints.br.CPF;

import java.time.LocalDate;

public record ClientCreateRequest(
        @NotBlank String name,
        @CPF @NotBlank String cpf,
        @PastOrPresent @JsonProperty("birth_date") LocalDate birthDate,
        @PositiveOrZero Long children,
        @PositiveOrZero Double income) {

        public ClientCreateRequest {

                if(!ValidationUtils.isValidCPF(cpf)) {
                        throw new ClientValidationException();
                }

                cpf = ValidationUtils.formatCPF(cpf);
        }

        public ClientRequest toClientRequest() {
            return new ClientRequest(name, cpf, birthDate, children, income);
        }
}

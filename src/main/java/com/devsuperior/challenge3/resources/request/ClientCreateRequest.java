package com.devsuperior.challenge3.resources.request;

import com.devsuperior.challenge3.services.utils.ValidationUtils;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.PositiveOrZero;
import org.hibernate.validator.constraints.br.CPF;

import java.time.LocalDate;

public record ClientCreateRequest(
        @NotBlank(message = "name is required") String name,
        @CPF(message = "CPF format is invalid") @NotBlank(message = "CPF is required") String cpf,
        @PastOrPresent(message = "birth date is invalid") LocalDate birthDate,
        @PositiveOrZero(message = "Children number must be positive") Long children,
        @PositiveOrZero(message = "Income must be positive") Double income) {

        public ClientCreateRequest {
                cpf = ValidationUtils.formatCPF(cpf);
        }

        public ClientRequest toClientRequest() {
            return new ClientRequest(name, cpf, birthDate, children, income);
        }
}

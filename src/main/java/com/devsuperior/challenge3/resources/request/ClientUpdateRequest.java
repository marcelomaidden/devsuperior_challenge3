package com.devsuperior.challenge3.resources.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.PositiveOrZero;

import java.time.LocalDate;

public record ClientUpdateRequest(
        @NotBlank(message = "name is required") String name,
        @PastOrPresent(message = "birth date is invalid") LocalDate birthDate,
        @PositiveOrZero(message = "Children number must be positive") Long children,
        @PositiveOrZero(message = "Income must be positive") Double income) {

        public ClientRequest toClientRequest() {
                return new ClientRequest(name, null, birthDate, children, income);
        }
}

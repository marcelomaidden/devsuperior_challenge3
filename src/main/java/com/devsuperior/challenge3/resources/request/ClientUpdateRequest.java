package com.devsuperior.challenge3.resources.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.PositiveOrZero;

import java.time.LocalDate;

public record ClientUpdateRequest(
        @NotBlank String name,
        @PastOrPresent @JsonProperty("birth_date") LocalDate birthDate,
        @PositiveOrZero Long children,
        @PositiveOrZero Double income) {

        public ClientRequest toClientRequest() {
                return new ClientRequest(name, null, birthDate, children, income);
        }
}

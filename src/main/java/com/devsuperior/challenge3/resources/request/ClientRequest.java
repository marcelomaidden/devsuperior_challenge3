package com.devsuperior.challenge3.resources.request;

import com.devsuperior.challenge3.services.exceptions.ClientValidationException;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.PositiveOrZero;

import java.time.LocalDate;
import java.util.Objects;

public class ClientRequest {
        @NotBlank(message = "name is required") String name;
        @PastOrPresent(message = "birth date is invalid") LocalDate birthDate;
        @PositiveOrZero(message = "Children number must be positive") Long children;
        @PositiveOrZero(message = "Income must be positive") Double income;

        public String getName() {
                return name;
        }

        public LocalDate getBirthDate() {
                try {
                        Objects.requireNonNull(birthDate, "birthDate is required");
                } catch (Exception e) {
                        throw new ClientValidationException(e.getMessage());
                }

                return birthDate;
        }

        public Long getChildren() {
                return children;
        }

        public Double getIncome() {
                return income;
        }
}

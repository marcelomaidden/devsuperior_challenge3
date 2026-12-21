package com.devsuperior.challenge3.services.utils;

import java.util.Objects;
import java.util.regex.Pattern;

public class ValidationUtils {
    public static final Pattern CPF_REGEX_PATTERN = Pattern.compile("^\\d{3}\\.?\\d{3}\\.?\\d{3}-?\\d{2}$");

    public static boolean isValidCPF(String cpf) {
        try {
            Objects.requireNonNull(cpf, "cpf is required");

            return cpf.matches(CPF_REGEX_PATTERN.pattern());
        } catch (Exception e) {
            return false;
        }
    }

    public static String formatCPF(String cpf) {
        return cpf == null ? null : cpf.replaceAll("\\D", "");
    }
}

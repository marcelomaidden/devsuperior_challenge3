package com.devsuperior.challenge3.resources.request;

import com.devsuperior.challenge3.services.utils.ValidationUtils;
import jakarta.validation.constraints.NotBlank;
import org.hibernate.validator.constraints.br.CPF;

public class ClientCreateRequest extends ClientRequest {
        @CPF(message = "CPF format is invalid") @NotBlank(message = "CPF is required") String cpf;

        public String getCpf() {
                return ValidationUtils.formatCPF(cpf);
        }
}

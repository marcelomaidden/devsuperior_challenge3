package com.devsuperior.challenge3.services.dto;

import com.devsuperior.challenge3.entities.Client;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

import java.time.LocalDate;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder(alphabetic = true)
public class ClientDto {
    private Long id;

    private String name;

    private String cpf;

    @JsonProperty("birth_date")
    private LocalDate birthDate;

    private Long children;

    private Double income;


    public static ClientDto from(Client client) {
        return ClientDto.builder()
                .id(client.getId())
                .name(client.getName())
                .income(client.getIncome())
                .cpf(client.getCpf())
                .birthDate(client.getBirthDate())
                .children(client.getChildren())
                .build();
    }

    public static ClientDto builder() {
        return new ClientDto();
    }

    public ClientDto id(Long id) {
        this.id = id;

        return this;
    }

    public ClientDto name(String name) {
        this.name = name;
        return this;
    }

    public ClientDto cpf(String cpf) {
        this.cpf = cpf;
        return this;
    }

    public ClientDto birthDate(LocalDate birthDate) {
        this.birthDate = birthDate;
        return this;
    }

    public ClientDto children(Long children) {
        this.children = children;
        return this;
    }

    public ClientDto income(Double income) {
        this.income = income;
        return this;
    }

    public ClientDto build() {
        return this;
    }

    public ClientDto() {}

    public String getName() {
        return name;
    }

    public Long getId() {
        return id;
    }

    public String getCpf() {
        return cpf;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public Long getChildren() {
        return children;
    }

    public Double getIncome() {
        return income;
    }

}

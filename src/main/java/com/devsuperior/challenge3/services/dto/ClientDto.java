package com.devsuperior.challenge3.services.dto;

import com.devsuperior.challenge3.entities.Client;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.LocalDate;

public class ClientDto {
    private String id;

    private String name;

    private String cpf;

    @JsonProperty("birth_date")
    private LocalDate birthDate;

    private Long children;

    private Double income;


    public static ClientDto from(Client client) {
        return ClientDto.builder()
                .income(client.getIncome())
                .name(client.getName())
                .cpf(client.getCpf())
                .birthDate(client.getBirthDate())
                .children(client.getChildren())
                .build();
    }

    public static ClientDto builder() {
        return new ClientDto();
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

    public void setName(String name) {
        this.name = name;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(LocalDate birthDate) {
        this.birthDate = birthDate;
    }

    public Long getChildren() {
        return children;
    }

    public void setChildren(Long children) {
        this.children = children;
    }

    public Double getIncome() {
        return income;
    }

    public void setIncome(Double income) {
        this.income = income;
    }
}

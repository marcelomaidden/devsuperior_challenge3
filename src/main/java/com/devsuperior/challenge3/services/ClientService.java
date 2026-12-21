package com.devsuperior.challenge3.services;

import com.devsuperior.challenge3.entities.Client;
import com.devsuperior.challenge3.repositories.ClientRepository;
import com.devsuperior.challenge3.resources.request.ClientCreateRequest;
import com.devsuperior.challenge3.resources.request.ClientRequest;
import com.devsuperior.challenge3.resources.request.ClientUpdateRequest;
import com.devsuperior.challenge3.services.dto.ClientDto;
import com.devsuperior.challenge3.services.exceptions.ClientNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class ClientService {

    @Autowired
    private ClientRepository clientRepository;

    public ClientDto getClientById(Long id) {
        Client client = clientRepository.findById(id).orElseThrow(ClientNotFoundException::new);

        return ClientDto.builder()
                .name(client.getName())
                .birthDate(client.getBirthDate())
                .children(client.getChildren())
                .cpf(client.getCpf())
                .income(client.getIncome())
                .build();
    }

    public Page<ClientDto> getClients(Pageable pageable) {
        return clientRepository.findAll(pageable)
                .map(ClientDto::from);
    }

    public ClientDto create(ClientCreateRequest request) {
        Client client = new Client();

        client.setCpf(request.cpf()); // cpf is set only on creation

        return saveAndReturnDto(client, request.toClientRequest());
    }

    public ClientDto update(ClientUpdateRequest request, Long id) {
        Client client = clientRepository.findById(id).orElseThrow(ClientNotFoundException::new);

        return  saveAndReturnDto(client, request.toClientRequest());
    }

    public void delete(Long id) {
        clientRepository.findById(id).orElseThrow(ClientNotFoundException::new);

        clientRepository.deleteById(id);
    }

    private ClientDto saveAndReturnDto(Client client, ClientRequest request) {
        client.setName(request.name());
        client.setBirthDate(request.birthDate());
        client.setChildren(request.children());
        client.setIncome(request.income());
        client = clientRepository.save(client);

        return ClientDto.from(client);
    }
}

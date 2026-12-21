package com.devsuperior.challenge3.repositories;

import com.devsuperior.challenge3.entities.Client;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClientRepository extends JpaRepository<Client, Long> {
}

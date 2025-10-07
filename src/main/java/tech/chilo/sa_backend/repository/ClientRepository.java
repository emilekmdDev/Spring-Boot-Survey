package tech.chilo.sa_backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import tech.chilo.entities.Client;

public interface ClientRepository extends JpaRepository<Client, Integer>{

}

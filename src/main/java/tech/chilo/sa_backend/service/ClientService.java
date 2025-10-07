package tech.chilo.sa_backend.service;

import org.springframework.stereotype.Service;

import tech.chilo.entities.Client;
import tech.chilo.sa_backend.repository.ClientRepository;

@Service
public class ClientService {
    
    private ClientRepository clientRepository;

    public ClientService(ClientRepository clientRepository){
        this.clientRepository=clientRepository;
    }

    public void creer(Client client){
        this.clientRepository.save(client);
    }
    
}

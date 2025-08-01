package tech.yann.sa.service;

import org.springframework.stereotype.Service;
import tech.yann.sa.entity.Client;
import tech.yann.sa.repository.ClientRepository;

import java.util.List;

@Service
public class ClientService {

    private final ClientRepository clientRepository;

    public ClientService(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }

    public List<Client> getAllClients() {

        return this.clientRepository.findAll();
    }

    public void addClient(Client client) {
        this.clientRepository.save(client);

    }
}

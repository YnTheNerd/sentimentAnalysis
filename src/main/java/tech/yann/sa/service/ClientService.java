package tech.yann.sa.service;

import org.springframework.stereotype.Service;
import tech.yann.sa.entity.Client;
import tech.yann.sa.repository.ClientRepository;

import java.util.List;
import java.util.Optional;

@Service
public class ClientService {

    private final ClientRepository clientRepository;

    public ClientService(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }

    public List<Client> getAllClients() {

        return this.clientRepository.findAll();
    }

    public Client addClient(Client client) {

        List<Client> alreadyClient = this.clientRepository.findByEmail(client.getEmail());
        if(alreadyClient.isEmpty()){
            this.clientRepository.save(client);
            return client;
        }else{
            return null;
        }


    }

//    public Client alreadyClient(Client client){
//        Client alreadyClient = this.clientRepository.findByEmail(client.getEmail()); //returns null if not... I guess
//        return alreadyClient;
//    }

    public Optional<Client> findClientById(int id) {
        return this.clientRepository.findById(id);

    }
}

package tech.yann.sa.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tech.yann.sa.entity.Client;
import tech.yann.sa.repository.ClientRepository;
import tech.yann.sa.service.ClientService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("api/client")
public class ClientController {

    private final ClientService clientService;

    public ClientController(ClientService clientService) {
        this.clientService = clientService;
    }

    @GetMapping
    public ResponseEntity<List<Client>> getClients(){
        List<Client> allClients = clientService.getAllClients();

        return ResponseEntity.status(HttpStatus.ACCEPTED).body(allClients);
    }

    @PostMapping
    public ResponseEntity<Client> addClient(@RequestBody Client client){

        Client clientToAdd = this.clientService.addClient(client);

        if(clientToAdd!=null){
            return ResponseEntity.status(HttpStatus.CREATED).body(client);
        }else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }

    }

    @GetMapping("/{id}")
    public ResponseEntity<Optional<Client>> findClientById(@PathVariable int id){
        Optional<Client> foundClient = this.clientService.findClientById(id);
        if(foundClient.isPresent()){
            return ResponseEntity.status(HttpStatus.ACCEPTED).body(foundClient);
        }else{
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }


    }




}

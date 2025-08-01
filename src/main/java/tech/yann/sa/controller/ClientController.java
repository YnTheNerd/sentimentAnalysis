package tech.yann.sa.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tech.yann.sa.entity.Client;
import tech.yann.sa.repository.ClientRepository;
import tech.yann.sa.service.ClientService;

import java.util.List;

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

        this.clientService.addClient(client);

        return ResponseEntity.status(HttpStatus.CREATED).body(client);
    }




}

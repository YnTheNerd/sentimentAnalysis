package tech.yann.sa.controller;


import org.springframework.web.bind.annotation.*;
import tech.yann.sa.entity.Client;
import tech.yann.sa.repository.ClientRepository;

@RestController
@RequestMapping(path="test")
public class TestController {
    private final ClientRepository clientRepository;

    public TestController(ClientRepository clientRepository){
        this.clientRepository = clientRepository;
    }


    @GetMapping("/string")
    public String getString(){
        return "Hello";
    }




}

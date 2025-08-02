package tech.yann.sa.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import tech.yann.sa.entity.Client;
import tech.yann.sa.entity.Sentiment;
import tech.yann.sa.service.SentimentService;

import java.util.List;

@RestController
@RequestMapping("api/sentiment")
public class SentimentController {

    private final SentimentService sentimentService;

    public SentimentController(SentimentService sentimentService) {
        this.sentimentService = sentimentService;
    }

    @GetMapping
    public ResponseEntity<List<Sentiment>> getAllSentiments(){

        List<Sentiment> allSentiments = this.sentimentService.getAllSentiments();

        return ResponseEntity.status(HttpStatus.ACCEPTED).body(allSentiments);
    }

    @PostMapping
    public ResponseEntity<Sentiment> addSentiment(@RequestBody Sentiment sentiment){

        this.sentimentService.addSentiment(sentiment);

        return ResponseEntity.status(HttpStatus.CREATED).body(sentiment);
    }

    //find a sentiment by its id
    @GetMapping("/{id}")
    public ResponseEntity<Sentiment> findSentimentById(@PathVariable int id){
        Sentiment foundSentiment = this.sentimentService.findSentimentById(id); // returns Sentiment Object if found, null if not.

        return new ResponseEntity<>(foundSentiment, HttpStatus.FOUND);
    }

    //find the client of a given sentiment by its id
    @GetMapping("/{sentimentId}/client")//{clientId}")
    public ResponseEntity<Client> findSentimentOfClientById(@PathVariable int sentimentId){//,@PathVariable int clientId){
        Sentiment foundSentiment = this.sentimentService.findSentimentById(sentimentId); // returns Sentiment Object if found, null if not.

        //if sentiment does not exist at all
        if(foundSentiment==null){
            return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
        }else{
            //sentiment does exist now we return the client associated to it
            return new ResponseEntity<>(foundSentiment.getClient(), HttpStatus.FOUND);
        }
    }
}

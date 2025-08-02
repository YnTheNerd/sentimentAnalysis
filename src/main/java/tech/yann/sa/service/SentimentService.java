package tech.yann.sa.service;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import tech.yann.sa.entity.Sentiment;
import tech.yann.sa.repository.SentimentRepository;

import java.util.List;
import java.util.Optional;

@Service
public class SentimentService {

    private final SentimentRepository sentimentRepository;

    public SentimentService(SentimentRepository sentimentRepository) {
        this.sentimentRepository = sentimentRepository;
    }

    public List<Sentiment> getAllSentiments() {
        return this.sentimentRepository.findAll();
    }


    public void addSentiment(Sentiment sentiment) {
        this.sentimentRepository.save(sentiment);
    }

    public Sentiment findSentimentById(int id) {
        Optional<Sentiment> sentimentOptional = this.sentimentRepository.findById(id);
        if(sentimentOptional.isPresent()){
            return sentimentOptional.get();

        }else{
            return null;
        }

    }
}

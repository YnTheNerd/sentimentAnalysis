package tech.yann.sa.service;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import tech.yann.sa.entity.Sentiment;
import tech.yann.sa.repository.SentimentRepository;

import java.util.List;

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
}

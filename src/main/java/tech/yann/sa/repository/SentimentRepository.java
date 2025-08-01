package tech.yann.sa.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tech.yann.sa.entity.Sentiment;

public interface SentimentRepository extends JpaRepository<Sentiment,Integer> {
}

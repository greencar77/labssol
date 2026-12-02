package com.example.kafka.producer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.example.kafka.model.DemoMessage;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;

import static com.example.kafka.KafkaTopicConfig.DEMO_TOPIC;

@Service
@EnableScheduling
public class KafkaProducerService {

    private static final Logger logger = LoggerFactory.getLogger(KafkaProducerService.class);

    private final KafkaTemplate<String, DemoMessage> kafkaTemplate;

    public KafkaProducerService(KafkaTemplate<String, DemoMessage> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    @Scheduled(fixedRate = 5000)
    public void sendMessage() {
        DemoMessage message = new DemoMessage(
                UUID.randomUUID(),
                Instant.now(),
                ThreadLocalRandom.current().nextBoolean() ? "accepted" : "ignored"
        );
        logger.info("Producing message: {}", message);
        this.kafkaTemplate.send(DEMO_TOPIC, message);
    }
}

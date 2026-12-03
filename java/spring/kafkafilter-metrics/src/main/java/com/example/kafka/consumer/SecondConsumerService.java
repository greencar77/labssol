package com.example.kafka.consumer;

import com.example.kafka.model.DemoMessage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import static com.example.kafka.KafkaTopicConfig.DEMO_TOPIC;

@Service
public class SecondConsumerService {

    private static final Logger logger = LoggerFactory.getLogger(SecondConsumerService.class);

    @KafkaListener(topics = DEMO_TOPIC, groupId = "demo-group2")
    public void consume(DemoMessage message) {
        logger.info("Consumed message: {}", message);
    }
}

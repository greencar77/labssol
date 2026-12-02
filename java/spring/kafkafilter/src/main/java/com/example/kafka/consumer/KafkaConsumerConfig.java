package com.example.kafka.consumer;

import com.example.kafka.model.DemoMessage;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.ConcurrentKafkaListenerContainerFactory;
import org.springframework.kafka.core.ConsumerFactory;

@Configuration
public class KafkaConsumerConfig {

    @Bean
    public ConcurrentKafkaListenerContainerFactory<String, DemoMessage> kafkaListenerContainerFactory(
            ConsumerFactory<String, DemoMessage> consumerFactory) {
        ConcurrentKafkaListenerContainerFactory<String, DemoMessage> factory =
                new ConcurrentKafkaListenerContainerFactory<>();
        factory.setConsumerFactory(consumerFactory);
        factory.setRecordFilterStrategy(record ->
                record.value() == null || !"accepted".equals(record.value().value()));
        return factory;
    }
}

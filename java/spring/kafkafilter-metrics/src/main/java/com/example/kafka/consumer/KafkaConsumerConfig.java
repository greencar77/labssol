package com.example.kafka.consumer;

import com.example.kafka.model.DemoMessage;
import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.ConcurrentKafkaListenerContainerFactory;
import org.springframework.kafka.core.ConsumerFactory;
import org.springframework.kafka.listener.adapter.RecordFilterStrategy;

@Configuration
public class KafkaConsumerConfig {

    @Bean
    public ConcurrentKafkaListenerContainerFactory<String, DemoMessage> kafkaListenerContainerFactory(
            ConsumerFactory<String, DemoMessage> consumerFactory,
            MeterRegistry meterRegistry) {
        ConcurrentKafkaListenerContainerFactory<String, DemoMessage> factory =
                new ConcurrentKafkaListenerContainerFactory<>();
        factory.setConsumerFactory(consumerFactory);
        factory.setRecordFilterStrategy(createRecordFilterStrategy(meterRegistry));
        return factory;
    }

    private RecordFilterStrategy createRecordFilterStrategy(MeterRegistry meterRegistry) {
        Counter filteredRecords = Counter.builder("kafka.filter.records")
                .tag("result", "filtered")
                .register(meterRegistry);
        Counter passedRecords = Counter.builder("kafka.filter.records")
                .tag("result", "passed")
                .register(meterRegistry);
        return record -> {
            boolean filtered = record.value() == null || !"accepted".equals(record.value().value());
            (filtered ? filteredRecords : passedRecords).increment();
            return filtered;
        };
    }
}

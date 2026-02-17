package com.example.kafka_consumer.listener;

import com.example.kafka_consumer.entity.EventEntity;
import com.example.kafka_consumer.repository.EventRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class KafkaEventListener {

    private final EventRepository repository;

    @KafkaListener(topics = "lag-demo-topic")
    public void consume(String message) {

        long start = System.currentTimeMillis();

        EventEntity entity = new EventEntity();
        entity.setPayload(message);

        repository.save(entity);

        long time = System.currentTimeMillis() - start;

        log.info("Insert took: {} ms", time);
    }
}


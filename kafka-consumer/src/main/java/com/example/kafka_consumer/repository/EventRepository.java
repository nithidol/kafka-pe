package com.example.kafka_consumer.repository;

import com.example.kafka_consumer.entity.EventEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EventRepository extends JpaRepository<EventEntity, Long> {
}

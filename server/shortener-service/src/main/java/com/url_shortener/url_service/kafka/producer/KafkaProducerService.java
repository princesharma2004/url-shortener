package com.url_shortener.url_service.kafka.producer;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.url_shortener.url_service.kafka.event.UrlCreated;
import com.url_shortener.url_service.kafka.topic.KafkaTopics;

@Service
public class KafkaProducerService {
	private final KafkaTemplate<String, UrlCreated> kafkaTemplate;

    public KafkaProducerService(
            KafkaTemplate<String, UrlCreated> kafkaTemplate
    ) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void publishUrlCreatedEvent(UrlCreated event) {

        kafkaTemplate.send(
                KafkaTopics.URL_CREATED,
                event
        );
    }
}

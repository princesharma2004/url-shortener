package com.url_shortener.redirect_service.kafka.producer;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.url_shortener.redirect_service.kafka.event.UrlClicked;
import com.url_shortener.redirect_service.kafka.topic.KafkaTopics;

@Service
public class KafkaProducerService {
	private final KafkaTemplate<String, UrlClicked> kafkaTemplate;

    public KafkaProducerService(
            KafkaTemplate<String, UrlClicked> kafkaTemplate
    ) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void publishUrlClickedEvent(UrlClicked event) {

        kafkaTemplate.send(
                KafkaTopics.URL_CLICKED,
                event
        );
    }
}

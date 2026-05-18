package com.url_shortener.url_service.kafka.consumer;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.url_shortener.url_service.kafka.event.UrlClicked;
import com.url_shortener.url_service.kafka.group.KafkaGroups;
import com.url_shortener.url_service.kafka.topic.KafkaTopics;
import com.url_shortener.url_service.repository.UrlRepository;

@Service
public class KafkaConsumerService {
	private final UrlRepository urlRepository;

    public KafkaConsumerService(UrlRepository urlRepository) {
        this.urlRepository = urlRepository;
    }
	
	@KafkaListener(topics = KafkaTopics.URL_CLICKED, groupId = KafkaGroups.URL_ANALYTICS_GROUP)
	public void consumeUrlClickedEvent(UrlClicked event) {
        urlRepository.incrementRedirectCount(event.getShortUrlCode());
    }
}

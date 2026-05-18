package com.url_shortener.redirect_service.kafka.consumer;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.url_shortener.redirect_service.entity.UrlMapping;
import com.url_shortener.redirect_service.kafka.event.UrlCreated;
import com.url_shortener.redirect_service.kafka.group.KafkaGroups;
import com.url_shortener.redirect_service.kafka.topic.KafkaTopics;
import com.url_shortener.redirect_service.repository.UrlMappingRepository;

@Service
public class KafkaConsumerService {
	private final UrlMappingRepository urlMappingRepository;

    public KafkaConsumerService(UrlMappingRepository urlMappingRepository) {
        this.urlMappingRepository = urlMappingRepository;
    }
	
	@KafkaListener(topics = KafkaTopics.URL_CREATED, groupId = KafkaGroups.REDIRECT_SERVICE_GROUP)
	public void consumeUrlCreatedEvent(UrlCreated event) {
		UrlMapping urlMapping = new UrlMapping(event.getShortUrlCode(), event.getOriginalUrl());
		urlMappingRepository.save(urlMapping);
    }
}

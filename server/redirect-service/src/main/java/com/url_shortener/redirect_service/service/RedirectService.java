package com.url_shortener.redirect_service.service;

import org.springframework.cache.annotation.Cacheable;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import com.url_shortener.redirect_service.entity.UrlMapping;
import com.url_shortener.redirect_service.exception.UrlNotFoundException;
import com.url_shortener.redirect_service.repository.UrlMappingRepository;
import com.url_shortener.redirect_service.kafka.event.UrlClicked;
import com.url_shortener.redirect_service.kafka.producer.KafkaProducerService;

@Service
public class RedirectService {
	private final UrlMappingRepository urlMappingRepository;
	private final KafkaProducerService kafkaProducerService;
	
	public RedirectService(UrlMappingRepository urlMappingRepository, KafkaProducerService kafkaProducerService) {
		super();
		this.urlMappingRepository = urlMappingRepository;
		this.kafkaProducerService = kafkaProducerService;
	}
	
	public UrlMapping retrieveUrlMapping(String shortUrlCode) {
        publishAnalytics(shortUrlCode);
        return getUrlMapping(shortUrlCode);
    }
	
	@Cacheable(value = "urlMappings", key = "#shortUrlCode")
	private UrlMapping getUrlMapping(String shortUrlCode) {
		UrlMapping urlMapping = urlMappingRepository
				.findById(shortUrlCode)
				.orElseThrow(() ->
                new UrlNotFoundException(
                        "URL not found for code: " + shortUrlCode
                ));
		
		return urlMapping;
	}
	
	@Async private void publishAnalytics(String shortUrlCode) {
		 kafkaProducerService.publishUrlClickedEvent(new UrlClicked(shortUrlCode));
	}
}

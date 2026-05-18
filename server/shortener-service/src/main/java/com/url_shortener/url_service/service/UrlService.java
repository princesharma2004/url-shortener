package com.url_shortener.url_service.service;

import java.math.BigInteger;
import java.util.concurrent.CompletableFuture;

import org.apache.commons.lang3.RandomStringUtils;
import org.springframework.stereotype.Service;

import com.url_shortener.url_service.dto.UrlRequest;
import com.url_shortener.url_service.entity.Url;
import com.url_shortener.url_service.exception.UrlNotFoundException;
import com.url_shortener.url_service.kafka.event.UrlCreated;
import com.url_shortener.url_service.kafka.producer.KafkaProducerService;
import com.url_shortener.url_service.repository.UrlRepository;

@Service
public class UrlService {
	private final UrlRepository urlRepository;
	private final KafkaProducerService kafkaProducerService;
	
	public UrlService(UrlRepository urlRepository, KafkaProducerService kafkaProducerService) {
		super();
		this.urlRepository = urlRepository;
		this.kafkaProducerService = kafkaProducerService;
	}
	
	public Url createShortUrl(UrlRequest urlRequest) {
		String randomShortUrlCode;
		do {
		    randomShortUrlCode = RandomStringUtils.secure().nextAlphanumeric(7);
		} while (urlRepository.existsById(randomShortUrlCode));
		
		Url url = new Url(randomShortUrlCode, urlRequest.getOriginalUrl(), BigInteger.ZERO);
		urlRepository.save(url);
		
		final String finalRandomShortUrlCode = randomShortUrlCode;
		CompletableFuture.runAsync(() -> kafkaProducerService.publishUrlCreatedEvent(
				new UrlCreated(
						finalRandomShortUrlCode,
						urlRequest.getOriginalUrl()
						)));
		
		return url;
	}
	
	public Url retrieveUrl(String shortUrlCode) {
		return urlRepository
				.findById(shortUrlCode)
				.orElseThrow(() ->
                new UrlNotFoundException(
                        "URL not found for code: " + shortUrlCode
                ));
	}
}

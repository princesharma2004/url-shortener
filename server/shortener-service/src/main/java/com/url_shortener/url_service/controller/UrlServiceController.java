package com.url_shortener.url_service.controller;

import java.net.URI;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.Link;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;

import com.url_shortener.url_service.configuration.AppConfiguration;
import com.url_shortener.url_service.dto.UrlRequest;
import com.url_shortener.url_service.dto.UrlResponse;
import com.url_shortener.url_service.entity.Url;
import com.url_shortener.url_service.service.UrlService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/urls")
public class UrlServiceController {
	@Autowired
	private AppConfiguration configuration;
	
	@Autowired
	private UrlService urlService;
	
	@PostMapping("/shortener")
	public ResponseEntity<EntityModel<UrlResponse>> urlShorten(@Valid @RequestBody UrlRequest urlRequest) {
		Url url = urlService.createShortUrl(urlRequest);
		
		UrlResponse urlResponse = new UrlResponse(
	                    url.getShortUrlCode(),
	                    url.getOriginalUrl(),
	                    url.getRedirectCount()
	            );
		
		URI uri = UriComponentsBuilder
		        .fromUriString(configuration.getUrl_prefix())
		        .pathSegment("urls", url.getShortUrlCode(), "analytics")
		        .build()
		        .toUri();
		
		EntityModel<UrlResponse> model = EntityModel.of(urlResponse);
		
		model.add(
			    Link.of(
			        UriComponentsBuilder
			            .fromUriString(configuration.getUrl_prefix())
			            .pathSegment("urls", "shortener")
			            .build()
			            .toUriString()
			    ).withRel("self")
			);
		
		model.add(
                Link.of(uri.toString())
                        .withRel("analytics")
        );
		
		model.add(
			    Link.of(
			        UriComponentsBuilder
			            .fromUriString(configuration.getRedirect_prefix())
			            .pathSegment("urls", url.getShortUrlCode())
			            .build()
			            .toUriString()
			    ).withRel("redirect")
			);
		
		return ResponseEntity.created(uri).body(model);
	}
	
	@GetMapping("/{shortUrlCode}/analytics")
	public ResponseEntity<EntityModel<UrlResponse>> urlAnalyticsn(@PathVariable String shortUrlCode) {
		Url url = urlService.retrieveUrl(shortUrlCode);
		
		UrlResponse urlResponse = new UrlResponse(
                url.getShortUrlCode(),
                url.getOriginalUrl(),
                url.getRedirectCount()
        );
		
		EntityModel<UrlResponse> model = EntityModel.of(urlResponse);
		
		model.add(
				Link.of(
				        UriComponentsBuilder
				            .fromUriString(configuration.getUrl_prefix())
				            .pathSegment("urls", url.getShortUrlCode(), "analytics")
				            .build()
				            .toUriString()
				    ).withRel("self")
        );
		
		model.add(
			    Link.of(
			        UriComponentsBuilder
			            .fromUriString(configuration.getUrl_prefix())
			            .pathSegment("urls", "shortener")
			            .build()
			            .toUriString()
			    ).withRel("create-short-url")
			);
		
		model.add(
			    Link.of(
			        UriComponentsBuilder
			            .fromUriString(configuration.getRedirect_prefix())
			            .pathSegment("urls", url.getShortUrlCode())
			            .build()
			            .toUriString()
			    ).withRel("redirect")
			);
		
		return ResponseEntity.ok(model);
	}
}

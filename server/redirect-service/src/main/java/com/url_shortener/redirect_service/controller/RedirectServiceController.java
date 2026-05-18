package com.url_shortener.redirect_service.controller;

import java.net.URI;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.url_shortener.redirect_service.entity.UrlMapping;
import com.url_shortener.redirect_service.service.RedirectService;


@RestController
@RequestMapping("/urls")
public class RedirectServiceController {
	@Autowired
	private RedirectService redirectService;
	
	@GetMapping("/{shortUrlCode}")
	public ResponseEntity<Void> urlAnalyticsn(@PathVariable String shortUrlCode) {
		UrlMapping urlMapping = redirectService.retrieveUrlMapping(shortUrlCode);
		
		return ResponseEntity
	            .status(HttpStatus.FOUND)
	            .location(URI.create(urlMapping.getOriginalUrl()))
	            .build();
	}
}

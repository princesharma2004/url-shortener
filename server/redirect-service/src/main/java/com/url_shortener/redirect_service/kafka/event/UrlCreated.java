package com.url_shortener.redirect_service.kafka.event;

public class UrlCreated {
	private String shortUrlCode;
	private String originalUrl;
	
	public UrlCreated() {
    }
	
	public UrlCreated(String shortUrlCode, String originalUrl) {
		super();
		this.shortUrlCode = shortUrlCode;
		this.originalUrl = originalUrl;
	}

	public String getShortUrlCode() {
		return shortUrlCode;
	}

	public void setShortUrlCode(String shortUrlCode) {
		this.shortUrlCode = shortUrlCode;
	}

	public String getOriginalUrl() {
		return originalUrl;
	}

	public void setOriginalUrl(String originalUrl) {
		this.originalUrl = originalUrl;
	}
}

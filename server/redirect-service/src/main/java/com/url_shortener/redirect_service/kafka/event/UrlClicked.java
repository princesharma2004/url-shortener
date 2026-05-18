package com.url_shortener.redirect_service.kafka.event;

public class UrlClicked {
	private String shortUrlCode;
	
	public UrlClicked() {
    }

	public UrlClicked(String shortUrlCode) {
		super();
		this.shortUrlCode = shortUrlCode;
	}

	public String getShortUrlCode() {
		return shortUrlCode;
	}

	public void setShortUrlCode(String shortUrlCode) {
		this.shortUrlCode = shortUrlCode;
	}
}

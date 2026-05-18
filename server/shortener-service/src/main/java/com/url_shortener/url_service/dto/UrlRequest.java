package com.url_shortener.url_service.dto;

import org.hibernate.validator.constraints.URL;
import jakarta.validation.constraints.NotBlank;

public class UrlRequest {

	@NotBlank(message = "Original URL is required")
    @URL(message = "Invalid URL format")
    private String originalUrl;
    
    public UrlRequest(@URL String originalUrl) {
		super();
		this.originalUrl = originalUrl;
	}

    public String getOriginalUrl() {
        return originalUrl;
    }

    public void setOriginalUrl(String originalUrl) {
        this.originalUrl = originalUrl;
    }

	@Override
	public String toString() {
		return "UrlRequest [originalUrl=" + originalUrl + "]";
	}
}

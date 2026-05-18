package com.url_shortener.redirect_service.entity;

import org.springframework.data.cassandra.core.mapping.PrimaryKey;
import org.springframework.data.cassandra.core.mapping.Table;

@Table
public class UrlMapping {
	
	@PrimaryKey
	private String shortUrlCode;
	private String originalUrl;
	
	protected UrlMapping() {
	}
	
	public UrlMapping(String shortUrlCode, String originalUrl) {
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

	@Override
	public String toString() {
		return "Url [shortUrlCode=" + shortUrlCode + ", originalUrl=" + originalUrl + "]";
	}
}

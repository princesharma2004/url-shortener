package com.url_shortener.url_service.entity;

import java.math.BigInteger;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Url {
	@Id
	private String shortUrlCode;
	private String originalUrl;
	private BigInteger redirectCount;
	
	protected Url() {
	}
	
	public Url(String shortUrlCode, String originalUrl, BigInteger redirectCount) {
		super();
		this.shortUrlCode = shortUrlCode;
		this.originalUrl = originalUrl;
		this.redirectCount = redirectCount;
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

	public BigInteger getRedirectCount() {
		return redirectCount;
	}

	public void setRedirectCount(BigInteger redirectCount) {
		this.redirectCount = redirectCount;
	}

	@Override
	public String toString() {
		return "Url [shortUrlCode=" + shortUrlCode + ", originalUrl=" + originalUrl + ", redirectCount=" + redirectCount
				+ "]";
	}
}

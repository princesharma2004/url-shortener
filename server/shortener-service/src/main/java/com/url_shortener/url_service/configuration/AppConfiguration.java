package com.url_shortener.url_service.configuration;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "gateway")
public class AppConfiguration {
	private String url_prefix;
	private String redirect_prefix;
	
	protected AppConfiguration() {
	}
	
	public AppConfiguration(String url_prefix, String redirect_prefix) {
		super();
		this.url_prefix = url_prefix;
		this.redirect_prefix = redirect_prefix;
	}

	public String getUrl_prefix() {
		return url_prefix;
	}

	public void setUrl_prefix(String url_prefix) {
		this.url_prefix = url_prefix;
	}

	public String getRedirect_prefix() {
		return redirect_prefix;
	}

	public void setRedirect_prefix(String redirect_prefix) {
		this.redirect_prefix = redirect_prefix;
	}
}

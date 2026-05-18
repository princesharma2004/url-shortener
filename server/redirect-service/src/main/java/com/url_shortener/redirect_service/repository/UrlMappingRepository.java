package com.url_shortener.redirect_service.repository;

import org.springframework.data.cassandra.repository.CassandraRepository;
import com.url_shortener.redirect_service.entity.UrlMapping;

public interface UrlMappingRepository extends CassandraRepository<UrlMapping, String> {
}

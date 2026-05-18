package com.url_shortener.url_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.url_shortener.url_service.entity.Url;

@Repository
public interface UrlRepository extends JpaRepository<Url, String> {
	@Modifying
	@Transactional
    @Query("""
        UPDATE Url u
        SET u.redirectCount = u.redirectCount + 1
        WHERE u.shortUrlCode = :shortUrlCode
    """)
	void incrementRedirectCount(@Param("shortUrlCode") String shortUrlCode);
}

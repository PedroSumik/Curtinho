package com.urlshortener.urlshortener.shortener.repository;
import org.springframework.data.mongodb.repository.MongoRepository;

import com.urlshortener.urlshortener.shortener.entity.ShortenerModel;

public interface ShortenerRepository extends MongoRepository<ShortenerModel, Long> {
    ShortenerModel findByShortUrl(String shortUrl);
    ShortenerModel findByUrlCode(String urlCode);
    ShortenerModel findByOriginalUrl(String originalUrl);
}

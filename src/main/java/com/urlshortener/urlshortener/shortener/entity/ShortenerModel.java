package com.urlshortener.urlshortener.shortener.entity;
import java.time.LocalDate;

import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;
import lombok.Data;

import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;

@Data
@Document(collection = "shortened_urls")
public class ShortenerModel {

    @Id
    private String id;

    @Indexed(unique = true)
    private String originalUrl;

    @Indexed(unique = true)
    private String shortUrl;

    @Indexed(unique = true)
    private String urlCode;

    @CreatedDate
    private LocalDate createdAt;
}

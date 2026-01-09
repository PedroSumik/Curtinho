package com.urlshortener.urlshortener.shortener.controller;
import java.net.URI;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.urlshortener.urlshortener.hash.HashUtil;
import com.urlshortener.urlshortener.shortener.entity.ShortenerModel;
import com.urlshortener.urlshortener.shortener.repository.ShortenerRepository;
import com.urlshortener.urlshortener.shortener.request.ShortenerRequest;
import com.urlshortener.urlshortener.shortener.utils.normalizeUrl;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

@RestController
@RequestMapping("/short")
public class ShortenerController {

    private final String URL_PREFIX = "www.curtinho.com/";

    @Autowired
    private ShortenerRepository shortenerRepository;

    @PostMapping
    public ResponseEntity<Object> shortenUrl(@RequestBody ShortenerRequest shortenerRequest) {
        try {
            String urlNormalized = normalizeUrl.normalize(shortenerRequest.getOriginalUrl());

            URI uri = new URI(urlNormalized);
            if (uri.getHost() == null) {
                throw new IllegalArgumentException("URL invalida");
            }

            ShortenerModel existingModel = shortenerRepository.findByOriginalUrl(urlNormalized);
            if (existingModel != null) {
                return ResponseEntity.status(HttpStatus.OK).body("URL já encurtada:" + existingModel.getShortUrl());
            }

            String encodeString = HashUtil.sha256(urlNormalized, 7);
            ShortenerModel shortenerModel = new ShortenerModel();

            shortenerModel.setUrlCode(encodeString);
            shortenerModel.setShortUrl(URL_PREFIX + encodeString);
            shortenerModel.setOriginalUrl(urlNormalized);
            shortenerRepository.save(shortenerModel);

            return ResponseEntity.status(HttpStatus.OK).body("URL encurtada: " + shortenerModel.getShortUrl());
        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "URL invalida");
        }
    }

    @GetMapping("/debug")
    public List<ShortenerModel> debug() {
        return shortenerRepository.findAll();
    }

    @DeleteMapping("/delete")
    public ResponseEntity<Object> deleteUrl() {
        try {
            shortenerRepository.deleteAll();
            return ResponseEntity.ok("URL's deletada com sucesso");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Não foi possível deletar as URL's");
        }    
    }

}

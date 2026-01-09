package com.urlshortener.urlshortener.app;

import java.net.URI;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import com.urlshortener.urlshortener.shortener.entity.ShortenerModel;
import com.urlshortener.urlshortener.shortener.repository.ShortenerRepository;
import jakarta.servlet.http.HttpServletResponse;

@Controller
@RequestMapping
public class AppController {
    @Autowired
    private ShortenerRepository shortenerRepository;

     @GetMapping("/{url}")
    public ResponseEntity<Object> getUrls(@PathVariable String url, HttpServletResponse httpServletResponse) {
        try {
            ShortenerModel model = shortenerRepository.findByUrlCode(url);
            return ResponseEntity.status(HttpStatus.FOUND).location(URI.create(model.getOriginalUrl())).build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("URL não encontrada");
        }    
    }
}

package com.spikerok.urlshortener.controller;

import com.spikerok.urlshortener.model.UrlMapping;
import com.spikerok.urlshortener.service.UrlService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping("/api")
public class UrlController {

    private final UrlService urlService;

    public UrlController(UrlService urlService) {
        this.urlService = urlService;
    }

    @PostMapping("/shorten")
    public ResponseEntity<UrlMapping> shortenUrl(@RequestParam String url) {
        UrlMapping mapping = urlService.shortenUrl(url);
        return ResponseEntity.ok(mapping);
    }

    @GetMapping("/{shortCode}")
    public ResponseEntity<Object> redirect(@PathVariable String shortCode) {
        return urlService.getOriginalUrl(shortCode)
                .map(original -> ResponseEntity.status(302).location(URI.create(original.getOriginalUrl())).build())
                .orElse(ResponseEntity.notFound().build());
    }
}

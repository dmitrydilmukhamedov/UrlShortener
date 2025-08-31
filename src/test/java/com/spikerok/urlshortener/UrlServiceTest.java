package com.spikerok.urlshortener;

import com.spikerok.urlshortener.model.UrlMapping;
import com.spikerok.urlshortener.repository.UrlRepository;
import com.spikerok.urlshortener.service.UrlService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class UrlServiceTest {

    private UrlRepository urlRepository;
    private UrlService urlService;

    @BeforeEach
    void setUp() {
        urlRepository = Mockito.mock(UrlRepository.class);
        urlService = new UrlService(urlRepository);
    }

    @Test
    void testShortenUrl() {
        String originalUrl = "https://example.com";
        UrlMapping mapping = new UrlMapping();
        mapping.setOriginalUrl(originalUrl);
        mapping.setShortCode("abc123");

        when(urlRepository.save(any(UrlMapping.class))).thenReturn(mapping);

        UrlMapping result = urlService.shortenUrl(originalUrl);

        assertNotNull(result.getShortCode());
        assertEquals(originalUrl, result.getOriginalUrl());
        verify(urlRepository, times(1)).save(any(UrlMapping.class));
    }

    @Test
    void testGetOriginalUrl() {
        UrlMapping mapping = new UrlMapping();
        mapping.setOriginalUrl("https://example.com");
        mapping.setShortCode("abc123");

        when(urlRepository.findByShortCode("abc123")).thenReturn(Optional.of(mapping));

        Optional<UrlMapping> result = urlService.getOriginalUrl("abc123");
        assertTrue(result.isPresent());
        assertEquals("https://example.com", result.get().getOriginalUrl());
    }
}

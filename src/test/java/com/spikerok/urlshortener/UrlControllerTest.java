package com.spikerok.urlshortener;

import com.spikerok.urlshortener.controller.UrlController;
import com.spikerok.urlshortener.model.UrlMapping;
import com.spikerok.urlshortener.service.UrlService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Optional;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(UrlController.class)
class UrlControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private UrlService urlService;

    @Test
    void testShortenUrl() throws Exception {
        UrlMapping mapping = new UrlMapping();
        mapping.setOriginalUrl("https://example.com");
        mapping.setShortCode("abc123");

        when(urlService.shortenUrl("https://example.com")).thenReturn(mapping);

        mockMvc.perform(post("/api/shorten")
                .param("url", "https://example.com")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.shortCode").value("abc123"))
                .andExpect(jsonPath("$.originalUrl").value("https://example.com"));
    }

    @Test
    void testRedirect() throws Exception {
        UrlMapping mapping = new UrlMapping();
        mapping.setOriginalUrl("https://example.com");
        mapping.setShortCode("abc123");

        when(urlService.getOriginalUrl("abc123")).thenReturn(Optional.of(mapping));

        mockMvc.perform(get("/api/abc123"))
                .andExpect(status().isFound())
                .andExpect(redirectedUrl("https://example.com"));
    }

    @Test
    void testRedirectNotFound() throws Exception {
        when(urlService.getOriginalUrl("xyz789")).thenReturn(Optional.empty());

        mockMvc.perform(get("/api/xyz789"))
                .andExpect(status().isNotFound());
    }
}

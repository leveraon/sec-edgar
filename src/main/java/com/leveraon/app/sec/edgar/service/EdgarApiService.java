package com.leveraon.app.sec.edgar.service;

import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.leveraon.app.sec.edgar.model.EdgarSubmission;

import reactor.core.publisher.Mono;

@Service
public class EdgarApiService {
	private final WebClient webClient;
    // Your contact info required by the SEC
    private static final String USER_AGENT = "Joe Doe contact@example.com";
    private static final String BASE_URL = "https://data.sec.gov";

    public EdgarApiService(WebClient.Builder webClientBuilder) {
        this.webClient = webClientBuilder.baseUrl(BASE_URL)
                // Set the required User-Agent header
                .defaultHeader(HttpHeaders.USER_AGENT, USER_AGENT)
                .build();
    }

    // Example method to fetch a company's submission data by CIK
    public Mono<EdgarSubmission> getSubmissionsByCik(String cik) {
        // Construct the full URL path for the CIK submission data
        String urlPath = String.format("/submissions/CIK%s.json", cik); // Remove leading zeros

        return webClient.get()
                .uri(urlPath)
                .retrieve()
                .bodyToMono(EdgarSubmission.class); // Map the JSON response to your Java class
    }
}

package com.leveraon.app.sec.edgar.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.leveraon.app.sec.edgar.model.EdgarSubmission;
import com.leveraon.app.sec.edgar.service.EdgarApiService;

import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/edgar")
public class EdgarController {

	private final EdgarApiService edgarService;

	public EdgarController(EdgarApiService edgarService) {
		this.edgarService = edgarService;
	}

	@GetMapping("/submissions/{cik}")
	public Mono<EdgarSubmission> getSubmissions(@PathVariable String cik) {
		// Handle input validation if necessary
		return edgarService.getSubmissionsByCik(cik);
	}
}
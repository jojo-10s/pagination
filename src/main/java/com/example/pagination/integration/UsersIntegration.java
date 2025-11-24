package com.example.pagination.integration;

import com.example.pagination.cache.CacheUtil;
import com.example.pagination.dto.ExternalApiResponse;
import com.example.pagination.exception.ExternalApiException;
import com.example.pagination.model.User;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Slf4j
@Component
@RequiredArgsConstructor
public class UsersIntegration {

	private final RestTemplate restTemplate;
	private final CacheUtil cacheUtil;

	@Value("${external.api.url}")
	private String externalApiUrl;

	public List<User> getAllUsers() {
		return cacheUtil.getOrCompute(
				"users",
				"allUsers",
				this::fetchFromApi
		);
	}

	private List<User> fetchFromApi() {
		log.info("Fetching from external API");
		try {
			ExternalApiResponse response = restTemplate.getForObject(externalApiUrl, ExternalApiResponse.class);
			List<User> users = response != null ? response.getUsers() : List.of();
			log.info("Fetched: {}", users.size());
			return users;
		} catch (Exception e) {
			log.error("API fetch failed: {}", e.getMessage());
			throw new ExternalApiException("External API unavailable: 404 Not Found");
		}
	}

}

package com.example.pagination.cache;

import com.example.pagination.integration.UsersIntegration;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class CachePreloader implements ApplicationRunner {

	private final UsersIntegration usersIntegration;

	@Override
	public void run(ApplicationArguments args) throws Exception {
		try {
			usersIntegration.getAllUsers();
			log.info("Cache pre-loaded success");
		} catch (Exception e) {
			log.warn("Cache pre-loading failed, but application will continue. Error: {}", e.getMessage());

		}
	}

}


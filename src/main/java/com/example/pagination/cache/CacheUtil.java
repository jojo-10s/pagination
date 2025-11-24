package com.example.pagination.cache;


import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.Cache;
import org.springframework.cache.CacheManager;
import org.springframework.stereotype.Component;

import java.util.function.Supplier;

@Slf4j
@Component
public class CacheUtil {

	private final CacheManager cacheManager;

	public CacheUtil(CacheManager cacheManager) {
		this.cacheManager = cacheManager;
	}

	public <T> T getOrCompute(String cacheName, String key, Supplier<T> supplier) {
		Cache cache = cacheManager.getCache(cacheName);
		if (cache == null) {
			return supplier.get();
		}

		Cache.ValueWrapper valueWrapper = cache.get(key);
		if (valueWrapper != null) {
			log.debug("Cache hit - cache: {}, key: {}", cacheName, key);
			return (T) valueWrapper.get();
		}

		log.debug("Cache miss - cache: {}, key: {}", cacheName, key);
		var value = supplier.get();
		cache.put(key, value);
		return value;
	}

}

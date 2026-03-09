package com.example.config;

import org.springframework.cache.CacheManager;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.cache.RedisCacheConfiguration;
import org.springframework.data.redis.cache.RedisCacheManager;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.connection.lettuce.LettuceConnectionFactory;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.serializer.StringRedisSerializer;
import java.time.Duration;


import org.springframework.data.redis.serializer.GenericJackson2JsonRedisSerializer;

@Configuration
public class RedisConfig {

    @Bean
    public RedisConnectionFactory connectionFactory() {
        return new LettuceConnectionFactory();
    }

    
    	@Bean
    	public RedisTemplate<String, Object> redisTemplate(RedisConnectionFactory connectionFactory) {
    	    RedisTemplate<String, Object> redisTemplate = new RedisTemplate<>();
    	    redisTemplate.setConnectionFactory(connectionFactory);  // injected, not called
    	    redisTemplate.setKeySerializer(new StringRedisSerializer());
    	    redisTemplate.setValueSerializer(new GenericJackson2JsonRedisSerializer());
    	    return redisTemplate;
    	}
    	
    	@Bean
    	public CacheManager cacheManager(RedisConnectionFactory connectionFactory) {
    	    RedisCacheConfiguration config = RedisCacheConfiguration.defaultCacheConfig()
    	        .entryTtl(Duration.ofMinutes(5))  // cache expires in 5 min
    	        .disableCachingNullValues();

    	    return RedisCacheManager.builder(connectionFactory)
    	        .cacheDefaults(config)
    	        .build();
    	}
       
    }

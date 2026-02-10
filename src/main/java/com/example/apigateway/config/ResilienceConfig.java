package com.example.apigateway.config;

import io.github.resilience4j.ratelimiter.RateLimiter;
import io.github.resilience4j.ratelimiter.RateLimiterConfig;
import java.time.Duration;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ResilienceConfig {

    @Bean
    public RateLimiter gatewayRateLimiter(
            @Value("${gateway.ratelimit.limit-for-period:50}") int limitForPeriod,
            @Value("${gateway.ratelimit.refresh-period:1s}") Duration refreshPeriod,
            @Value("${gateway.ratelimit.timeout:0}") Duration timeout) {
        RateLimiterConfig config = RateLimiterConfig.custom()
                .limitForPeriod(limitForPeriod)
                .limitRefreshPeriod(refreshPeriod)
                .timeoutDuration(timeout)
                .build();
        return RateLimiter.of("gatewayRateLimiter", config);
    }
}
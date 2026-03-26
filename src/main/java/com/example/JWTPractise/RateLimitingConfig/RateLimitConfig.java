package com.example.JWTPractise.RateLimitingConfig;

import io.github.bucket4j.Bandwidth;
import io.github.bucket4j.Bucket;
import io.github.bucket4j.Refill;

import java.time.Duration;

public class RateLimitConfig {

    public static Bucket newBucket() {
// 5 requests allowed per minute
        Bandwidth limit = Bandwidth.classic(
                5, // capacity
                Refill.intervally(5, Duration.ofMinutes(1))
        );

        return Bucket.builder()
                .addLimit(limit)
                .build();
    }
}

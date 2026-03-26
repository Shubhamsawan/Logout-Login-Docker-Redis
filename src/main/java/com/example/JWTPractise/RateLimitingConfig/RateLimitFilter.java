package com.example.JWTPractise.RateLimitingConfig;

import io.github.bucket4j.Bucket;
import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class RateLimitFilter implements Filter {

    //logic for api running on same bucket
//    private final Bucket bucket = RateLimitConfig.newBucket();

    // Map to store bucket for each API
    private final Map<String, Bucket> bucketCache = new ConcurrentHashMap<>();

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse res = (HttpServletResponse) response;
        String apiPath = req.getRequestURI(); // Get API path

        // Skip Swagger endpoints restrict swagger
        if (apiPath.contains("swagger") || apiPath.contains("api-docs") || apiPath.contains("webjars")) {
            chain.doFilter(request, response);
            return;
        }

        // Get bucket for this API (or Create bucket if not present)
        Bucket bucket = bucketCache.computeIfAbsent(apiPath, k -> RateLimitConfig.newBucket());

        // Consume token
        if (bucket.tryConsume(1)) {
            // request allowed
            chain.doFilter(request, response);
        } else {
            // limit exceeded
            res.setStatus(429);
            res.setContentType("application/json");
            res.getWriter().write("{\"message\":\"Too many requests - Rate limit exceeded. Try after 1 minute\"}");
        }

        //logic one bucket for all api
//        if (bucket.tryConsume(1)) {
//            chain.doFilter(request, response);
//        } else {
//            res.setStatus(429);
//            res.getWriter().write("Too many requests - Rate limit exceeded Try after 1 minute");
//        }
    }
}

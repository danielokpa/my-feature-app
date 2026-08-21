package com.example.todo.common.config;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;
import java.io.IOException;
import java.util.Collections;

public class ApiKeyAuthenticationFilter extends OncePerRequestFilter {

    private static final String AUTH_HEADER = "x-product-key";
    private final String validApiKey;

    // 💡 Pass the dynamic key via constructor injection
    public ApiKeyAuthenticationFilter(String validApiKey) {
        this.validApiKey = validApiKey;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws IOException, ServletException {
            
        // ⚡ FIX: Place it on LINE 1 so nothing can bypass it
        System.out.println("👉 FILTER TRIGGERED | Path: " + request.getRequestURI() + " | Expected Key: '" + this.validApiKey + "' | Received Key: '" + request.getHeader("x-product-key") + "'");


        String requestHeaderKey = request.getHeader(AUTH_HEADER);

        // Bypass security validation for public Swagger and Auth paths
        String path = request.getRequestURI();
        if (path.startsWith("/swagger-ui") || path.startsWith("/v3/api-docs") || path.startsWith("/api/auth")) {
            filterChain.doFilter(request, response);
            return;
        }

        if (requestHeaderKey == null) {
            throw new BadCredentialsException("API Key missing in request headers (" + AUTH_HEADER + ")");
        }

        if (!validApiKey.equals(requestHeaderKey)) {
            throw new BadCredentialsException("Invalid API Key provided.");
        }

        // Key is valid; establish stateless session validation inside Spring Security context
        UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(
                "ProductClient", null, Collections.emptyList());
        SecurityContextHolder.getContext().setAuthentication(authentication);

        filterChain.doFilter(request, response);
    }
}

package com.paypal.api_gateway.filter;

import java.util.List;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import com.paypal.api_gateway.util.JwtUtil;
import io.jsonwebtoken.Claims;
import reactor.core.publisher.Mono;

@Component
public class JwtAuthFilter implements GlobalFilter, Ordered {

    private final JwtUtil jwtUtil;

    // Spring auto-wires the newly refactored instance bean utility layout path
    public JwtAuthFilter(JwtUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
    }

    private static final List<String> PUBLIC_PATHS = List.of(
            "/auth/signup",
            "/auth/login"
    );

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        String path = exchange.getRequest().getPath().value();
        String normalizedPath = path.replaceAll("/+$", "");

        System.out.println("🔍 Processing Secure Filter Path Discovery: " + normalizedPath);

        // 1. strictly ignore JWT authorization step ONLY for explicit user-auth core onboarding paths
        if (PUBLIC_PATHS.contains(normalizedPath)) {
            System.out.println("🟢 Public path match discovered. Routing onward.");
            return chain.filter(exchange);
        }

        // 2. Strict intercept verification loop for all transactions/accounts services paths
        String authHeader = exchange.getRequest().getHeaders().getFirst(HttpHeaders.AUTHORIZATION);

        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            System.err.println("❌ Blocking incoming gateway path route request: Invalid bearer signature context frame profile");
            exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
            return exchange.getResponse().setComplete();
        }

        try {
            String token = authHeader.substring(7);
            
            // Invoke signature mapping analysis framework checks using the unified property parameters instance
            Claims claims = jwtUtil.validateToken(token);
            System.out.println("✅ Security Signature Verified Cleanly. Subject identifier context: " + claims.getSubject());

            Object userIdObj = claims.get("userId");
            String userId = (userIdObj != null) ? String.valueOf(userIdObj) : "";

            // Mutate and append variables context to target resource path
            ServerWebExchange authenticatedExchange = exchange.mutate()
                    .request(exchange.getRequest().mutate()
                            .header("X-User-Email", claims.getSubject())
                            .header("X-User-Id", userId) 
                            .header("X-User-Role", claims.get("role", String.class))
                            .build())
                    .build();

            return chain.filter(authenticatedExchange);

        } catch (Exception e) {
            System.err.println("❌ Security Framework Context Denied Route Intercept: " + e.getMessage());
            exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
            return exchange.getResponse().setComplete();
        }
    }

    @Override
    public int getOrder() {
        return -100;
    }
}
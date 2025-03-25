package com.artineer.artineer_renewal.config;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import org.springframework.web.util.ContentCachingRequestWrapper;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

@Component
@Slf4j
public class suspiciousRequestFilter extends OncePerRequestFilter {

    private final List<Integer> statusCodes = Arrays.asList(
            401, 403, 404, 405, 418, 429, 451
    );
    private final List<String> suspiciousKeywords = List.of("androxgh0st", "debug", "cmd", "0x", "[]");

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {

        // URI 검사
        String uri = request.getRequestURI();
        String query = request.getQueryString();

        if (query != null && suspiciousKeywords.stream().anyMatch(query::contains)) {
            // 랜덤화된 상태코드로 오탐 유도
            int randomStatus = statusCodes.get(new Random().nextInt(statusCodes.size()));
            response.sendError(randomStatus, "Access Denied (randomized)");
//            response.sendError(HttpServletResponse.SC_FORBIDDEN, "POST / is not allowed.");

            log.warn("[Forbidden URI] Suspicious Parameter: {} at {}\nDetail parameter: {}",
                    request.getRequestURI(),
                    request.getRemoteAddr(),
                    query);
            return;
        }

        if ("POST".equalsIgnoreCase(request.getMethod())) {
//            String body = new BufferedReader(new InputStreamReader(request.getInputStream()))
//                    .lines().collect(Collectors.joining("\n"));

            if (uri.equals("/") ||
//                    suspiciousKeywords.stream().anyMatch(body::contains) ||
                    request.getHeader("User-Agent").contains("Go-http-client")
            ) {
                // 랜덤화된 상태코드로 오탐 유도
                int randomStatus = statusCodes.get(new Random().nextInt(statusCodes.size()));
                response.sendError(randomStatus, "Access Denied (randomized)");
//            response.sendError(HttpServletResponse.SC_FORBIDDEN, "POST / is not allowed.");

                log.warn("[Forbidden POST] Suspicious Parameter: {} at {}\nString query: {}",
                        uri,
                        request.getRemoteAddr(),
                        query);
                return;
            }
        }

        filterChain.doFilter(request, response);
    }
}

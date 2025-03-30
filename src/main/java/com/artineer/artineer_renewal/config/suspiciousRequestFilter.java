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
import java.util.Optional;

@Component
@Slf4j
public class suspiciousRequestFilter extends OncePerRequestFilter {

    private final List<Integer> statusCodes = Arrays.asList(
            401, 403, 404, 405, 418, 429, 451
    );
    private final List<String> suspiciousKeywords = List.of("androxgh0st", "debug", "cmd", "0x", "[]", "../", "..\\");

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {

        // URI 검사
        String uri = request.getRequestURI();
        String query = request.getQueryString();

        if (suspiciousKeywords.stream().anyMatch(uri::contains)) {
            // 랜덤화된 상태코드로 오탐 유도
            int randomStatus = statusCodes.get(new Random().nextInt(statusCodes.size()));
            response.sendError(randomStatus, "Access Denied (randomized)");
            customLogging(request);
            return;
        }

        if (query != null && suspiciousKeywords.stream().anyMatch(query::contains)) {
            // 랜덤화된 상태코드로 오탐 유도
            int randomStatus = statusCodes.get(new Random().nextInt(statusCodes.size()));
            response.sendError(randomStatus, "Access Denied (randomized)");
            customLogging(request);
            return;
        }

        if ("POST".equalsIgnoreCase(request.getMethod())) {

            if (uri.equals("/") ||
//                    suspiciousKeywords.stream().anyMatch(body::contains) ||
                    request.getHeader("User-Agent").contains("Go-http-client")
            ) {
                // 랜덤화된 상태코드로 오탐 유도
                int randomStatus = statusCodes.get(new Random().nextInt(statusCodes.size()));
                response.sendError(randomStatus, "Access Denied (randomized)");
                customLogging(request);
                return;
            }
        }

        filterChain.doFilter(request, response);
    }


    private void customLogging(HttpServletRequest request) {

        String ip = Optional.ofNullable(request.getHeader("X-Forwarded-For"))
                .map(h -> h.split(",")[0] + "(X-Forwarded-For)")
                .orElse(request.getRemoteAddr());

        String method = request.getMethod();
        String uri = request.getRequestURI();
        String query = request.getQueryString();
        String userAgent = request.getHeader("User-Agent");
        String referer = request.getHeader("Referer");
        String sessionId = request.getSession(false) != null ? request.getSession(false).getId() : "N/A";
        String body = "N/A";
        try {
            // 리퀘스트 바디스트림 읽으면 이후 바디 버퍼를 잃게 되니 주의(1회만 읽기 가능)
            body = new BufferedReader(new InputStreamReader(request.getInputStream()))
                    .lines().collect(Collectors.joining("\n"));
        } catch (IOException e) {
            log.error(e.getMessage());
        }


        log.warn("""
                        [Suspicious Request Detected]\s
                        Method       : {}
                        URI          : {}
                        Query        : {}
                        Client IP    : {}
                        User-Agent   : {}
                        Referer      : {}
                        Session ID   : {}
                        body         : {}""",
                method,
                uri,
                query,
                ip,
                userAgent,
                referer,
                sessionId,
                body
        );
    }
}
package com.hyedam.instagram.global.session;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.util.AntPathMatcher;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;
import java.util.UUID;

/**
 * 요청 헤더의 세션키로 세션을 조회해 SessionContext(ThreadLocal)에 담는다.
 * 유효하지 않은 세션키는 무시하고(비로그인 상태로) 통과시키며, 인증 필요 여부는 각 API에서 판단한다.
 */
public class SessionFilter extends OncePerRequestFilter {

    private static final AntPathMatcher PATH_MATCHER = new AntPathMatcher();

    private final SessionStore sessionStore;
    private final String headerName;
    private final List<String> excludedPaths;

    public SessionFilter(SessionStore sessionStore, String headerName, List<String> excludedPaths) {
        this.sessionStore = sessionStore;
        this.headerName = headerName;
        this.excludedPaths = List.copyOf(excludedPaths);
    }

    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) {
        String uri = request.getRequestURI();
        return excludedPaths.stream().anyMatch(pattern -> PATH_MATCHER.match(pattern, uri));
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {
        String sessionKey = request.getHeader(headerName);
        if (StringUtils.hasText(sessionKey)) {
            sessionStore.find(sessionKey)
                    .ifPresent(memberId -> SessionContext.set(sessionKey, memberId));
        }
        try {
            filterChain.doFilter(request, response);
        } finally {
            // 스레드풀 재사용으로 인한 세션 누수 방지
            SessionContext.clear();
        }
    }
}
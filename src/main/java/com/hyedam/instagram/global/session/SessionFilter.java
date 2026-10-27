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
 * excludedRoutes는 (HTTP 메서드, 경로패턴) 쌍으로, 메서드까지 일치해야 제외된다.
 */
public class SessionFilter extends OncePerRequestFilter {

    private static final AntPathMatcher PATH_MATCHER = new AntPathMatcher();

    private final SessionStore sessionStore;
    private final String headerName;
    private final List<ExcludedRoute> excludedRoutes;

    public SessionFilter(SessionStore sessionStore, String headerName, List<ExcludedRoute> excludedRoutes) {
        this.sessionStore = sessionStore;
        this.headerName = headerName;
        this.excludedRoutes = List.copyOf(excludedRoutes);
    }

    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) {
        String uri = request.getRequestURI();
        String method = request.getMethod();
        return excludedRoutes.stream().anyMatch(route -> route.matches(method, uri));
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
            SessionContext.clear();
        }
    }

    /** method가 "*"이면 메서드 무관, 그 외엔 메서드까지 정확히 일치해야 매칭 */
    public record ExcludedRoute(String method, String pathPattern) {
        boolean matches(String requestMethod, String requestUri) {
            boolean methodMatches = method.equals("*") || method.equalsIgnoreCase(requestMethod);
            return methodMatches && PATH_MATCHER.match(pathPattern, requestUri);
        }
    }
}
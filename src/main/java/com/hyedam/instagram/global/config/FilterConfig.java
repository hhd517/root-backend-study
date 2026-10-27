package com.hyedam.instagram.global.config;

import com.hyedam.instagram.global.session.SessionFilter;
import com.hyedam.instagram.global.session.SessionStore;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class FilterConfig {

    private static final List<String> SESSION_EXCLUDED_PATHS = List.of(
            "/api/v1/members",          // 회원가입(POST)만 정확히 매칭 (하위 /{id}는 제외 안 됨)
            "/api/v1/auth/login",
            "/swagger-ui/**",
            "/v3/api-docs/**"
    );

    @Bean
    public FilterRegistrationBean<SessionFilter> sessionFilter(
            SessionStore sessionStore,
            @Value("${session.header-name:Session-Key}") String headerName
    ) {
        FilterRegistrationBean<SessionFilter> registration =
                new FilterRegistrationBean<>(new SessionFilter(sessionStore, headerName, SESSION_EXCLUDED_PATHS));
        registration.addUrlPatterns("/*");
        registration.setOrder(1);
        return registration;
    }
}
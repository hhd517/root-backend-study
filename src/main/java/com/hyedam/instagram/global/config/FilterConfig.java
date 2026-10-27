package com.hyedam.instagram.global.config;

import com.hyedam.instagram.global.session.SessionFilter;
import com.hyedam.instagram.global.session.SessionFilter.ExcludedRoute;
import com.hyedam.instagram.global.session.SessionStore;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class FilterConfig {

    private static final List<ExcludedRoute> SESSION_EXCLUDED_ROUTES = List.of(
            new ExcludedRoute("POST", "/api/v1/members"),   // 회원가입만 제외 (PATCH/DELETE는 그대로 세션 필요)
            new ExcludedRoute("POST", "/api/v1/auth/login"),
            new ExcludedRoute("*", "/swagger-ui/**"),
            new ExcludedRoute("*", "/v3/api-docs/**")
    );

    @Bean
    public FilterRegistrationBean<SessionFilter> sessionFilter(
            SessionStore sessionStore,
            @Value("${session.header-name:Session-Key}") String headerName
    ) {
        FilterRegistrationBean<SessionFilter> registration =
                new FilterRegistrationBean<>(new SessionFilter(sessionStore, headerName, SESSION_EXCLUDED_ROUTES));
        registration.addUrlPatterns("/*");
        registration.setOrder(1);
        return registration;
    }
}
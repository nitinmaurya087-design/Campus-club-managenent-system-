package com.campusclub.portal.config;

import com.campusclub.portal.filter.AuthenticationFilter;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.*;

@Configuration
public class FilterConfig {
    @Bean
    FilterRegistrationBean<AuthenticationFilter> authenticationFilter() {
        AuthenticationFilter filter = new AuthenticationFilter();
        FilterRegistrationBean<AuthenticationFilter> bean = new FilterRegistrationBean<>(filter);
        bean.setOrder(2); bean.addUrlPatterns("/api/*"); return bean;
    }
}

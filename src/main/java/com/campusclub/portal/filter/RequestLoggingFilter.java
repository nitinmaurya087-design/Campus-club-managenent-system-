package com.campusclub.portal.filter;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.*;
import org.springframework.stereotype.Component;
import java.io.IOException;

@Component
public class RequestLoggingFilter implements Filter {
    private static final Logger log = LoggerFactory.getLogger(RequestLoggingFilter.class);
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
        HttpServletRequest http = (HttpServletRequest) request;
        long start = System.nanoTime();
        try { chain.doFilter(request, response); }
        finally { log.info("{} {} completed in {} ms", http.getMethod(), http.getRequestURI(), (System.nanoTime() - start) / 1_000_000); }
    }
}

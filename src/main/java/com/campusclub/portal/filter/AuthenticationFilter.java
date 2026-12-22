package com.campusclub.portal.filter;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;

public class AuthenticationFilter implements Filter {
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
        HttpServletRequest http = (HttpServletRequest) request;
        String path = http.getRequestURI().substring(http.getContextPath().length());
        boolean publicPath = path.equals("/") || path.equals("/index") || path.startsWith("/css/") || path.startsWith("/js/")
            || path.startsWith("/images/") || path.startsWith("/api/auth/");
        if (publicPath || http.getSession(false) != null && http.getSession(false).getAttribute("studentId") != null) {
            chain.doFilter(request, response); return;
        }
        if (path.startsWith("/api/")) { ((HttpServletResponse) response).sendError(401, "Authentication required"); }
        else ((HttpServletResponse) response).sendRedirect("/?loginRequired=true");
    }
}

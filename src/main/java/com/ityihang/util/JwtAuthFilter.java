package com.ityihang.util;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

public class JwtAuthFilter implements Filter {

    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse res = (HttpServletResponse) response;

        // 放行 OPTIONS 请求（浏览器跨域预检）
        if ("OPTIONS".equalsIgnoreCase(req.getMethod())) {
            chain.doFilter(request, response);
            return;
        }

        String authHeader = req.getHeader("Authorization");

        if(authHeader == null || !authHeader.startsWith("Bearer ")){
            res.setStatus(401);
            res.setContentType("application/json;charset=utf-8");
            res.getWriter().write("{\"code\":0,\"msg\":\"需要登录\",\"data\":null}");
            return;
        }

        String token = authHeader.substring(7);

        if(!new JwtUtil().validateToken(token)){
            res.setStatus(401);
            res.setContentType("application/json;charset=utf-8");
            res.getWriter().write("{\"code\":0,\"msg\":\"令牌无效或已过期\",\"data\":null}");
            return;
        }

        Integer userId = new JwtUtil().parseUserId(token);
        req.setAttribute("userId", userId);

        chain.doFilter(request,response);

    }

}

package com.ityihang.util;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

public class JwtAuthFilter implements Filter {

    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        // 把通用的 request 转成 HTTP 版本，才能用 getHeader()
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse res = (HttpServletResponse) response;

        // 现在 req 就能调 getHeader 了
        String authHeader = req.getHeader("Authorization");

        if(authHeader == null || !authHeader.startsWith("Bearer ")){
            res.setStatus(401);
            res.setContentType("application/json;charset=utf-8");
            res.getWriter().write("{\"error\":\"需要登录\"}");
            return;
        }

        String token = authHeader.substring(7);

        if(!new JwtUtil().validateToken(token)){
            res.setStatus(401);
            res.setContentType("application/json;charset=utf-8");
            res.getWriter().write("{\"error\":\"令牌无效或已过期\"}");
            return;
        }

        Integer userId = new JwtUtil().parseUserId(token);
        req.setAttribute("userId", userId);

        chain.doFilter(request,response);

    }

}
